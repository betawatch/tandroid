// default package

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class vq3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public qh2 f;
    public o7b h;
    public uq3 n;
    public s5b r;
    public sq3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        o7b o7bVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || i21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = pm.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, jq7.x1);
                return;
            }
            return;
        }
        if (this.c || this.r == null) {
            return;
        }
        if (this.w != null) {
            if (i >= 30) {
                getContext().getContentResolver().delete(this.w, null);
                this.w = null;
            } else if (i < 29) {
                try {
                    new File(this.w.toString()).delete();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        uq3 uq3Var = this.n;
        if (uq3Var != null) {
            uq3Var.a();
            this.n = null;
        }
        sq3 sq3Var = this.s;
        if (sq3Var != null) {
            sq3Var.a(true);
            this.s = null;
        }
        if (o7bVar != null) {
            this.e = true;
            o7bVar.a(new pq3(this, (byte) 0));
        }
        d();
        if (o7bVar == null) {
            b();
        }
    }

    public final void b() {
        s5b s5bVar;
        if (!this.e || (s5bVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (s5bVar.D()) {
            this.d = true;
            uq3 uq3Var = new uq3(getContext());
            this.n = uq3Var;
            uq3Var.setOnCancelListener(new pq3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = pm.t0(false);
            this.s = new sq3(this.a, this.r, t0, new qq3(this, t0, b), new rq3(this, (byte) 0), new pq3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = pm.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, md6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new qq3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        uq3 uq3Var = this.n;
        if (uq3Var != null) {
            uq3Var.a();
            this.n = null;
        }
        uq3 uq3Var2 = new uq3(getContext());
        this.n = uq3Var2;
        uq3Var2.b(R.raw.error, 3500, str);
        this.b.addView(this.n);
    }

    public final void d() {
        boolean z = this.x;
        boolean z2 = this.c;
        boolean z3 = false;
        if (z != (z2 && !this.d)) {
            boolean z4 = z2 && !this.d;
            this.x = z4;
            if (z4) {
                pm.R3(this, this.f);
            } else {
                pm.Q3(this, R.drawable.media_download);
            }
        }
        if (this.y != (this.c && this.d)) {
            clearAnimation();
            ViewPropertyAnimator animate = animate();
            if (this.c && this.d) {
                z3 = true;
            }
            this.y = z3;
            animate.alpha(z3 ? 0.4f : 1.0f).start();
        }
    }

    public void setEntry(s5b s5bVar) {
        this.w = null;
        this.r = s5bVar;
        sq3 sq3Var = this.s;
        if (sq3Var != null) {
            sq3Var.a(true);
            this.s = null;
        }
        uq3 uq3Var = this.n;
        if (uq3Var != null) {
            uq3Var.a();
            this.n = null;
        }
        if (s5bVar == null) {
            this.c = false;
            d();
        }
    }
}
