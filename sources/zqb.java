// default package

import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.app.RemoteAction;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.provider.Settings;
import android.util.Rational;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zqb {
    public final bf3 a;
    public LaunchActivity b;
    public crb c;
    public t86 d;
    public gn8 e;
    public gn8 f;
    public hn8 g;
    public View h;
    public boolean i;
    public boolean j;
    public c37 k;
    public String n;
    public boolean o;
    public boolean q;
    public String r;
    public boolean u;
    public final RectF l = new RectF();
    public final int[] m = new int[2];
    public final Rect p = new Rect();
    public final StringBuilder s = new StringBuilder();
    public final ArrayList t = new ArrayList();
    public final uk v = new uk(this, 13);

    public zqb(bf3 bf3Var) {
        this.a = bf3Var;
    }

    public final void a(gn8 gn8Var) {
        PictureInPictureParams b = b(gn8Var);
        String str = this.r;
        if (str == null || !str.equals(this.n)) {
            this.n = this.r;
            bm.t3(this.b, b);
        }
    }

    public final PictureInPictureParams b(gn8 gn8Var) {
        PictureInPictureParams.Builder c = al.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int U0 = gn8Var.a.U0();
        dn8 dn8Var = gn8Var.a;
        int R1 = dn8Var.R1();
        if (U0 > 0 && R1 > 0) {
            float f = U0 / R1;
            Rational rational = f < 0.45f ? new Rational(45, 100) : f > 2.35f ? new Rational(rv7.K3, 100) : new Rational(U0, R1);
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = gn8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(gn8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        dn8Var.m2(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            cn8 cn8Var = (cn8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) cn8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, cn8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, cn8Var.b);
            String str = cn8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(cn8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            uk ukVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(ukVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(ukVar, intentFilter);
            }
        }
        c.setActions(arrayList);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            RemoteAction remoteAction2 = (RemoteAction) arrayList.get(i3);
            sb.append('|');
            sb.append(remoteAction2.getTitle());
            sb.append(remoteAction2.isEnabled());
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 31) {
            if (i4 >= 31 && gn8Var.c != 2) {
                z = true;
            }
            c.setAutoEnterEnabled(z);
            sb.append('|');
            sb.append(z);
        }
        this.r = sb.toString();
        return c.build();
    }

    public final void c() {
        LaunchActivity launchActivity;
        h();
        if (this.u && (launchActivity = this.b) != null) {
            this.u = false;
            try {
                launchActivity.unregisterReceiver(this.v);
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        crb crbVar = this.c;
        if (crbVar != null) {
            bm.E2(crbVar);
            this.c = null;
        }
        t86 t86Var = this.d;
        if (t86Var != null) {
            t86Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        Bitmap bitmap;
        t86 t86Var;
        crb crbVar;
        tp4 tp4Var;
        gn8 gn8Var = this.f;
        hn8 hn8Var = this.g;
        View view = this.h;
        bf3.h("system: exit to app");
        if (gn8Var != null && view == null && hn8Var != null && gn8Var.d != 1 && hn8Var.isAvailable()) {
            try {
                bitmap = hn8Var.getBitmap();
            } catch (Throwable th) {
                bg4.g(th, true);
            }
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = false;
            this.o = false;
            t86Var = this.d;
            if (t86Var != null) {
                t86Var.b(false);
            }
            crbVar = this.c;
            if (crbVar != null) {
                crbVar.a(null, null);
            }
            bf3 bf3Var = this.a;
            if (gn8Var != null) {
                dn8 dn8Var = gn8Var.a;
                if (view != null) {
                    gn8Var.c = gn8Var.d;
                    dn8Var.o(view);
                    dn8Var.s0(view);
                    bf3Var.d();
                    return;
                }
                if (hn8Var != null) {
                    if (gn8Var.d != 1 || (tp4Var = gn8Var.e) == null) {
                        gn8Var.c = (byte) 0;
                        SurfaceTexture surfaceTexture = hn8Var.a;
                        hn8Var.a = null;
                        if (surfaceTexture == null && Build.VERSION.SDK_INT >= 26) {
                            surfaceTexture = al.d();
                        }
                        if (surfaceTexture != null) {
                            dn8Var.y(surfaceTexture, bitmap);
                        }
                    } else {
                        gn8Var.c = (byte) 1;
                        tp4Var.l = hn8Var;
                        bm.E2(hn8Var);
                        tp4Var.k.addView(hn8Var, 0, h3f.c(-1.0f, -1));
                        tp4Var.a();
                        tp4Var.l();
                    }
                    bf3Var.d();
                    return;
                }
            }
            bf3Var.d();
        }
        bitmap = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = false;
        this.o = false;
        t86Var = this.d;
        if (t86Var != null) {
        }
        crbVar = this.c;
        if (crbVar != null) {
        }
        bf3 bf3Var2 = this.a;
        if (gn8Var != null) {
        }
        bf3Var2.d();
    }

    public final boolean e(gn8 gn8Var, Rect rect) {
        if (this.b != null) {
            if (gn8Var.g()) {
                tp4 tp4Var = gn8Var.e;
                RectF rectF = this.l;
                tp4Var.g(rectF);
                rectF.round(rect);
            } else {
                gn8Var.a.p0(rect);
            }
            if (!rect.isEmpty()) {
                View decorView = this.b.getWindow().getDecorView();
                int[] iArr = this.m;
                decorView.getLocationOnScreen(iArr);
                rect.offset(-iArr[0], -iArr[1]);
                float width = rect.width() / rect.height();
                if (rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight()) && Math.abs(((rect.width() / rect.height()) / width) - 1.0f) < 0.02f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(Object obj) {
        gn8 gn8Var;
        if (Build.VERSION.SDK_INT >= 35 && ct8.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (gn8Var = this.e) != null) {
            i(gn8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b == null || (i = Build.VERSION.SDK_INT) < 26 || i >= 31 || this.f != null) {
            return;
        }
        j();
        gn8 gn8Var = this.e;
        if (gn8Var != null) {
            PictureInPictureParams b = b(gn8Var);
            i(this.e);
            try {
                if (this.b.enterPictureInPictureMode(b)) {
                    return;
                }
                d();
            } catch (Exception e) {
                bg4.g(e, true);
                d();
            }
        }
    }

    public final void h() {
        c37 c37Var = this.k;
        if (c37Var != null) {
            try {
                synchronized (c37.c) {
                    c37.d.remove(c37Var.a.i);
                }
                c37Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(gn8 gn8Var) {
        tp4 tp4Var;
        if (this.c == null || this.b == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("system: start enter, from state ");
        byte b = gn8Var.c;
        dn8 dn8Var = gn8Var.a;
        sb.append((int) b);
        bf3.h(sb.toString());
        Rect rect = new Rect();
        if (!e(gn8Var, rect)) {
            rect.setEmpty();
        }
        this.f = gn8Var;
        hn8 hn8Var = null;
        this.e = null;
        this.o = true;
        gn8Var.d = gn8Var.c;
        View r0 = gn8Var.e == null ? dn8Var.r0(this.b) : null;
        boolean z = r0 != null && rect.isEmpty();
        t86 t86Var = this.d;
        if (t86Var != null && !z) {
            t86Var.b(true);
        }
        if (r0 != null) {
            if (z) {
                r0.setVisibility(4);
            }
            this.c.a(r0, rect);
            dn8Var.K1(r0);
        } else if (gn8Var.c != 1 || (tp4Var = gn8Var.e) == null) {
            hn8Var = new hn8(this.b);
            this.c.a(hn8Var, rect);
            dn8Var.K0(hn8Var);
        } else {
            hn8 hn8Var2 = tp4Var.l;
            tp4Var.l = null;
            tp4Var.d();
            tp4Var.m();
            if (hn8Var2 != null) {
                bm.E2(hn8Var2);
            }
            this.c.a(hn8Var2, rect);
            hn8Var = hn8Var2;
        }
        this.c.bringToFront();
        this.g = hn8Var;
        this.h = r0;
        gn8Var.c = (byte) 2;
        k(gn8Var);
    }

    public final void j() {
        gn8 gn8Var;
        tp4 tp4Var;
        LaunchActivity launchActivity = this.b;
        if (launchActivity == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        gn8 gn8Var2 = this.f;
        if (gn8Var2 != null) {
            if (!this.o) {
                a(gn8Var2);
            }
            k(this.f);
            return;
        }
        if (!d7f.a(launchActivity) || Settings.canDrawOverlays(this.b)) {
            gn8Var = null;
        } else {
            ArrayList arrayList = (ArrayList) this.a.c;
            int size = arrayList.size() - 1;
            while (true) {
                if (size >= 0) {
                    gn8Var = (gn8) arrayList.get(size);
                    boolean z = gn8Var.a.L0() != 1;
                    dn8 dn8Var = gn8Var.a;
                    if (z && gn8Var.c == 0 && dn8Var.E0() == null && dn8Var.J0() && dn8Var.d1()) {
                        break;
                    } else {
                        size--;
                    }
                } else {
                    gn8Var = null;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        gn8 gn8Var3 = (gn8) arrayList.get(size2);
                        boolean z2 = gn8Var3.a.L0() != 1;
                        dn8 dn8Var2 = gn8Var3.a;
                        if (z2 && gn8Var3.c == 1 && dn8Var2.d1() && ((tp4Var = gn8Var3.e) == null ? !(!gn8Var3.g || gn8Var3.h) : !(tp4Var.g || tp4Var.m != null)) && (gn8Var == null || dn8Var2.v() > gn8Var.a.v())) {
                            gn8Var = gn8Var3;
                        }
                    }
                    if (gn8Var == null) {
                        for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                            gn8 gn8Var4 = (gn8) arrayList.get(size3);
                            boolean z3 = gn8Var4.a.L0() != 1;
                            dn8 dn8Var3 = gn8Var4.a;
                            if (z3 && gn8Var4.c == 0 && dn8Var3.r1() && dn8Var3.d1() && (gn8Var == null || dn8Var3.v() > gn8Var.a.v())) {
                                gn8Var = gn8Var4;
                            }
                        }
                    }
                }
            }
        }
        this.e = gn8Var;
        if (gn8Var != null) {
            this.j = true;
            a(gn8Var);
        } else if (this.j) {
            this.j = false;
            this.n = null;
            bm.a3(this.b);
        }
        h();
    }

    public final void k(gn8 gn8Var) {
        xo8 m1 = gn8Var != null ? gn8Var.a.m1() : null;
        if (m1 == null) {
            h();
            return;
        }
        c37 c37Var = this.k;
        if (c37Var != null) {
            d47 d47Var = c37Var.a;
            d47Var.t();
            if (d47Var.t.a == m1) {
                return;
            }
        }
        h();
        try {
            w27 w27Var = new w27(this.b, m1);
            w27Var.c = "utils-pip-media-session";
            this.k = w27Var.a();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
