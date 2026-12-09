// default package

import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class xwe {
    public static boolean a(LinearLayout linearLayout, MotionEvent motionEvent, int i) {
        float f = i;
        return motionEvent.getX() >= f && motionEvent.getY() >= f && motionEvent.getX() <= ((float) (linearLayout.getWidth() - i)) && motionEvent.getY() <= ((float) (linearLayout.getHeight() - i));
    }

    public static boolean b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        if (str != null) {
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            String trim = (str2 == null ? "" : str2.toLowerCase(locale)).trim();
            if (trim.isEmpty()) {
                return true;
            }
            for (int i = 0; i < lowerCase.length(); i++) {
                if ((i == 0 || Character.isWhitespace(lowerCase.charAt(i - 1))) && lowerCase.startsWith(trim, i)) {
                    return true;
                }
            }
        }
        return false;
    }
}
