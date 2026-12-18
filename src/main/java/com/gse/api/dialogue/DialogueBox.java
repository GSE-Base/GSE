package com.gse.api.dialogue;

import com.gse.api.dialogue.enums.TextOffset;
import com.gse.api.object.ObjectApi;
import com.gse.utils.math.Vec3;
import it.unimi.dsi.fastutil.booleans.BooleanPredicate;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;

public class DialogueBox {
    // As much as I want full customizability, having the user able to customize the animated text sounds like a pain
    // to implement, so this is all they're going to get.
    private TextOffset offset = TextOffset.LEFT;

    private float yPlacement;
    private float width, height; // Ratio of the screen, for example 0.5x0.5 on a 1920x1080 is 960x540;

    // Decide if nothing should be render outside the box.
    private boolean scissor = true;

    // The user get to customize the dialogue box design, therefore they can access objects.
    private final List<StoredObject> objects = new ArrayList<>();

    @Accessors(fluent = true)
    @Getter
    @Setter
    public static class StoredObject {
        private ObjectApi object;

        // If the values is not null, then these value will be used to initiate the object instead.
        // Otherwise, the user have to provide the value themselves.
        public StoredObject(ObjectApi object, Object[] values) {
            this.object = object;

            if (values != null) {
                try {
                    // This should ALWAYS be the first constructor.
                    // Of course the user likely won't provide all the values, the editor should handle this.
                    this.object = (ObjectApi) object.getClass().getConstructors()[0].newInstance(values);
                } catch (Exception ignored) {}
            }
        }

        // If this is left as null as the object will always show up, otherwise it won't... pretty simple.
        // Example use case is when an object can have different appearance depends on the values the user provide.
        // Although ideally the object should still be separated as it's not perfect for performance.
        private BooleanPredicate predicate;

        // This should be relative to the dialogue box placement.
        private float x, y;
        private Vec3 rotation = Vec3.ZERO;
    }
}
