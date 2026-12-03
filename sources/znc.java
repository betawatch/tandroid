// default package

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class znc {
    public static final fj a = new fj(20);
    public static final fj b = new fj(21);
    private static Path c;
    public static Outline d;
    public static Rect e;

    public static void a(Canvas canvas, u88 u88Var, km7 km7Var) {
        Path path;
        Outline outline;
        Rect rect;
        ViewOutlineProvider outlineProvider = u88Var.getOutlineProvider();
        if (canvas.isHardwareAccelerated() || Build.VERSION.SDK_INT < 24 || !u88Var.getClipToOutline() || outlineProvider == null) {
            km7Var.a(canvas);
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (c == null) {
                c = new Path();
                d = new Outline();
                e = new Rect();
            }
            path = c;
            outline = d;
            rect = e;
            outline.setEmpty();
            rect.setEmpty();
        } else {
            path = new Path();
            outline = new Outline();
            rect = new Rect();
        }
        Path path2 = path;
        outlineProvider.getOutline(u88Var, outline);
        path2.rewind();
        if (outline.isEmpty() || !outline.getRect(rect)) {
            km7Var.a(canvas);
            return;
        }
        float radius = outline.getRadius();
        float f = rect.left;
        float f2 = rect.top;
        if (radius > 0.0f) {
            path2.addRoundRect(f, f2, rect.right, rect.bottom, radius, radius, Path.Direction.CW);
        } else {
            path2.addRect(f, f2, rect.right, rect.bottom, Path.Direction.CW);
        }
        int save = canvas.save();
        canvas.clipPath(path2);
        km7Var.a(canvas);
        canvas.restoreToCount(save);
    }
}
