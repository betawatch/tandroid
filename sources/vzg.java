// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class vzg {
    public static dc7 a(View view) {
        if (view instanceof pd2) {
            return ((pd2) view).getMessageObject();
        }
        if (view instanceof pm1) {
            return ((pm1) view).getMessageObject();
        }
        return null;
    }

    public static dc7 b(View view) {
        if (view instanceof pd2) {
            return ((pd2) view).getPrimaryMessageObject();
        }
        if (view instanceof pm1) {
            return ((pm1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        return (view instanceof pd2) || (view instanceof pm1);
    }

    public static boolean d(View view) {
        return view instanceof pd2 ? ((pd2) view).getCurrentMessagesGroup() == null : view instanceof pm1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof pd2) {
            ((pd2) view).setShowTopic(z);
        } else if (view instanceof pm1) {
            ((pm1) view).setShowTopic(z);
        }
    }
}
