// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yw8 extends vw8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public yw8(String str) {
        long j;
        this.b = str;
        this.c = null;
        File file = new File(str);
        try {
            j = file.length();
        } catch (Throwable unused) {
            j = 0;
        }
        this.e = j;
        String name = file.getName();
        this.d = name;
        String[] split = name.split("\\.");
        String str2 = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str2;
        int p1 = an.p1(name, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (TextUtils.isEmpty(str2)) {
            this.n = null;
            return;
        }
        TextPaint textPaint = new TextPaint(1);
        dd9.o(textPaint, an.M(13.0f));
        textPaint.setColor(fqd.v0(null, fqd.kj, false));
        this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, an.M(34.0f), TextUtils.TruncateAt.END), textPaint, an.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public static xw8 d(View view, String str, String str2, TLRPC.Document document, hh7 hh7Var) {
        xw8 xw8Var = new xw8();
        xw8Var.a.setColor(fqd.v0(null, fqd.A6, false));
        xw8Var.b.setColor(fqd.v0(null, fqd.s6, false));
        xw8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        xw8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(an.M(21.0f));
        xw8Var.c.f(fqd.Te, fqd.Ue, fqd.fd, fqd.gd);
        if (hh7.V3(document)) {
            if (hh7.i3(document)) {
                TLRPC.PhotoSize y = gk4.y(document.thumbs, an.M(22.0f), true, null, false);
                xw8Var.c.i(gk4.y(document.thumbs, an.M(44.0f), true, y, true), y, document, hh7Var);
            } else {
                String u0 = hh7.u0(document, true);
                boolean isEmpty = TextUtils.isEmpty(u0);
                RadialProgress2 radialProgress22 = xw8Var.c;
                if (isEmpty) {
                    radialProgress22.h(null, null, null);
                } else {
                    radialProgress22.g(u0);
                }
            }
            xw8Var.c.setIcon(0, false, false);
        } else {
            xw8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        xw8Var.e = str;
        xw8Var.f = str2;
        xw8Var.m = -1;
        xw8Var.g = null;
        xw8Var.h = null;
        xw8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new ww8(xw8Var));
        return xw8Var;
    }

    @Override // vw8
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - an.M(34.0f)) / 2.0f, an.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public yw8(Uri uri) {
        this.b = null;
        this.c = uri;
        String w = MediaController.w(uri);
        this.d = w;
        String[] split = w.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int p1 = an.p1(w, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            dd9.o(textPaint, an.M(13.0f));
            textPaint.setColor(fqd.v0(null, fqd.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, an.M(34.0f), TextUtils.TruncateAt.END), textPaint, an.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
