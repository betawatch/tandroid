// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yue {
    public final nn a;
    public ValueAnimator b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final jte k;
    public final int l;
    public int m = 0;
    public float n = 0.0f;
    public int o;
    public int p;
    public boolean q;
    public ValueAnimator r;

    public yue(TLRPC.User user, jte jteVar, int i) {
        this.k = jteVar;
        this.l = i;
        boolean e = il6.e(512);
        long o = zfe.o(user);
        if (!e || o == 0) {
            return;
        }
        nn nnVar = new nn(i, 13, jteVar, false);
        this.a = nnVar;
        nnVar.j(o, false);
        nnVar.k(-16777216);
        nnVar.w = this.m;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.b = ofFloat;
        ofFloat.addUpdateListener(new kob(this, jteVar, (byte) 6));
        this.e = an.M(12.0f) + this.c;
        this.f = an.M(12.0f) + this.d;
        SecureRandom secureRandom = Utilities.b;
        this.c = an.M(12.0f) + secureRandom.nextInt(an.M(16.0f));
        this.d = an.M(12.0f) + secureRandom.nextInt(an.M(16.0f));
        this.b.setInterpolator(new LinearInterpolator());
        this.b.addListener(new xue(this));
        this.b.setDuration(2000L);
    }

    public final void a(Canvas canvas) {
        nn nnVar = this.a;
        if (nnVar == null) {
            return;
        }
        canvas.save();
        float f = this.n;
        canvas.scale(f, f, this.o / 2.0f, an.M(300.0f));
        canvas.translate(this.i - this.p, this.j);
        int i = this.g;
        int i2 = this.h;
        int i3 = this.l;
        nnVar.setBounds(i, i2, i + i3, i3 + i2);
        nnVar.w = this.m;
        nnVar.draw(canvas);
        canvas.restore();
    }

    public final void b(int i, int i2) {
        gn gnVar;
        nn nnVar = this.a;
        if (nnVar != null) {
            this.i = i;
            this.j = i2;
            this.k.invalidate();
            if (this.q) {
                return;
            }
            byte b = 0;
            Drawable drawable = nnVar.f[0];
            if (!(drawable instanceof pn) || ((gnVar = ((pn) drawable).k) != null && gnVar.B())) {
                byte b2 = 1;
                this.q = true;
                this.p = this.i > this.o / 2 ? an.M(12.0f) : -an.M(12.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(new d93(0.34d, 1.36d, 0.64d, 1.0d));
                ofFloat.addUpdateListener(new wue(this, b));
                ofFloat.setDuration(350L);
                ofFloat.setStartDelay(180L);
                ofFloat.start();
                ValueAnimator ofInt = ValueAnimator.ofInt(0, e38.d4, e38.d4);
                ofInt.setInterpolator(d93.f);
                ofInt.addUpdateListener(new wue(this, b2));
                ofInt.setStartDelay(180L);
                ofInt.setDuration(350L);
                ofInt.start();
            }
        }
    }
}
