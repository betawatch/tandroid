// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xf8 extends FrameLayout {
    public final sze a;
    public final e61 b;
    public final au3 c;
    public aof d;
    public long e;
    public float f;
    public bv4 h;
    public xjf n;
    public Runnable r;

    public xf8(Context context, ave aveVar, kn0 kn0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, aveVar);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        aVar.setTitle(md6.M0(2131751128, null));
        aVar.M(-1, false);
        aVar.L(587202559, false);
        aVar.setActionBarMenuOnItemClick(new kn5(this, (byte) 28));
        addView(aVar, f2i.e(-1, -2, 55));
        sze szeVar = new sze(context, null, null, aveVar, kn0Var);
        this.a = szeVar;
        szeVar.b1 = true;
        addView(szeVar, f2i.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        e61 e61Var = new e61(aveVar, context, true);
        this.b = e61Var;
        e61Var.i(md6.M0(2131751129, null), false, true);
        e61Var.f();
        addView(e61Var, f2i.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        au3 au3Var = new au3(context, md6.M0(2131751130, null));
        this.c = au3Var;
        au3Var.setOnClickListener(new zy4(this, context, aveVar, (byte) 16));
        addView(au3Var, f2i.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        szeVar.setDelegate(new u38(this));
    }

    public final void a(vp6 vp6Var, aof aofVar, ave aveVar) {
        int i;
        e61 e61Var = this.b;
        e61Var.a = aveVar;
        e61Var.I = false;
        e61Var.updateColors();
        int i2 = vp6Var.F;
        if (i2 <= 0 || (i = vp6Var.G) <= 0) {
            this.f = 1.39f;
        } else {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        }
        this.d = aofVar;
        long j = vp6Var.d;
        if (j >= 0) {
            this.e = j;
            aofVar.p0(j, false);
        } else {
            this.e = aofVar.S();
        }
        String path = aofVar.J.getPath();
        long U = aofVar.U();
        m64 m64Var = aofVar.d;
        m64Var.B1();
        this.a.u(false, path, U, m64Var.b0);
        long U2 = aofVar.U();
        float max = 2.8f / Math.max(60L, U2);
        float max2 = (1.0f - max) * (this.e / Math.max(1L, aofVar.U()));
        sze szeVar = this.a;
        szeVar.setVideoLeft(max2);
        szeVar.setVideoRight(max2 + max);
        szeVar.d1 = 0L;
        szeVar.e1 = U2;
        mze mzeVar = szeVar.h;
        if (mzeVar != null) {
            mzeVar.a(true);
        }
        szeVar.p();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(xjf xjfVar) {
        this.n = xjfVar;
    }
}
