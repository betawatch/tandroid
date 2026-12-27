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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vzb {
    public final qh3 a;
    public LaunchActivity b;
    public yzb c;
    public ze6 d;
    public hu8 e;
    public hu8 f;
    public iu8 g;
    public View h;
    public boolean i;
    public boolean j;
    public n97 k;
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
    public final tl v = new tl(this, 13);

    public vzb(qh3 qh3Var) {
        this.a = qh3Var;
    }

    public final void a(hu8 hu8Var) {
        PictureInPictureParams b = b(hu8Var);
        String str = this.r;
        if (str == null || !str.equals(this.n)) {
            this.n = this.r;
            an.v3(this.b, b);
        }
    }

    public final PictureInPictureParams b(hu8 hu8Var) {
        PictureInPictureParams.Builder c = zl.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int R = hu8Var.a.R();
        eu8 eu8Var = hu8Var.a;
        int q0 = eu8Var.q0();
        if (R > 0 && q0 > 0) {
            float f = R / q0;
            Rational rational = f < 0.45f ? new Rational(45, 100) : f > 2.35f ? new Rational(q28.K3, 100) : new Rational(R, q0);
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = hu8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(hu8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        eu8Var.w0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            du8 du8Var = (du8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) du8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, du8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, du8Var.b);
            String str = du8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(du8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            tl tlVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(tlVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(tlVar, intentFilter);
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
            if (i4 >= 31 && hu8Var.c != 2) {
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
                lk4.g(e, true);
            }
        }
        yzb yzbVar = this.c;
        if (yzbVar != null) {
            an.F2(yzbVar);
            this.c = null;
        }
        ze6 ze6Var = this.d;
        if (ze6Var != null) {
            ze6Var.a();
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
        ze6 ze6Var;
        yzb yzbVar;
        lu4 lu4Var;
        hu8 hu8Var = this.f;
        iu8 iu8Var = this.g;
        View view = this.h;
        qh3.e("system: exit to app");
        if (hu8Var != null && view == null && iu8Var != null && hu8Var.d != 1 && iu8Var.isAvailable()) {
            try {
                bitmap = iu8Var.getBitmap();
            } catch (Throwable th) {
                lk4.g(th, true);
            }
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = false;
            this.o = false;
            ze6Var = this.d;
            if (ze6Var != null) {
                ze6Var.b(false);
            }
            yzbVar = this.c;
            if (yzbVar != null) {
                yzbVar.a(null, null);
            }
            qh3 qh3Var = this.a;
            if (hu8Var != null) {
                eu8 eu8Var = hu8Var.a;
                if (view != null) {
                    hu8Var.c = hu8Var.d;
                    eu8Var.m(view);
                    eu8Var.G(view);
                    qh3Var.d();
                    return;
                }
                if (iu8Var != null) {
                    if (hu8Var.d != 1 || (lu4Var = hu8Var.e) == null) {
                        hu8Var.c = (byte) 0;
                        SurfaceTexture surfaceTexture = iu8Var.a;
                        iu8Var.a = null;
                        if (surfaceTexture == null && Build.VERSION.SDK_INT >= 26) {
                            surfaceTexture = zl.d();
                        }
                        if (surfaceTexture != null) {
                            eu8Var.q(surfaceTexture, bitmap);
                        }
                    } else {
                        hu8Var.c = (byte) 1;
                        lu4Var.m = iu8Var;
                        an.F2(iu8Var);
                        lu4Var.l.addView(iu8Var, 0, hyg.c(-1.0f, -1));
                        lu4Var.a();
                        lu4Var.l();
                    }
                    qh3Var.d();
                    return;
                }
            }
            qh3Var.d();
        }
        bitmap = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = false;
        this.o = false;
        ze6Var = this.d;
        if (ze6Var != null) {
        }
        yzbVar = this.c;
        if (yzbVar != null) {
        }
        qh3 qh3Var2 = this.a;
        if (hu8Var != null) {
        }
        qh3Var2.d();
    }

    public final boolean e(hu8 hu8Var, Rect rect) {
        if (this.b != null) {
            if (hu8Var.g()) {
                lu4 lu4Var = hu8Var.e;
                RectF rectF = this.l;
                lu4Var.g(rectF);
                rectF.round(rect);
            } else {
                hu8Var.a.E(rect);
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
        hu8 hu8Var;
        if (Build.VERSION.SDK_INT >= 35 && g09.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (hu8Var = this.e) != null) {
            i(hu8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b == null || (i = Build.VERSION.SDK_INT) < 26 || i >= 31 || this.f != null) {
            return;
        }
        j();
        hu8 hu8Var = this.e;
        if (hu8Var != null) {
            PictureInPictureParams b = b(hu8Var);
            i(this.e);
            try {
                if (this.b.enterPictureInPictureMode(b)) {
                    return;
                }
                d();
            } catch (Exception e) {
                lk4.g(e, true);
                d();
            }
        }
    }

    public final void h() {
        n97 n97Var = this.k;
        if (n97Var != null) {
            try {
                synchronized (n97.c) {
                    n97.d.remove(n97Var.a.i);
                }
                n97Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(hu8 hu8Var) {
        lu4 lu4Var;
        if (this.c == null || this.b == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("system: start enter, from state ");
        byte b = hu8Var.c;
        eu8 eu8Var = hu8Var.a;
        sb.append((int) b);
        qh3.e(sb.toString());
        Rect rect = new Rect();
        if (!e(hu8Var, rect)) {
            rect.setEmpty();
        }
        this.f = hu8Var;
        iu8 iu8Var = null;
        this.e = null;
        this.o = true;
        hu8Var.d = hu8Var.c;
        View F = hu8Var.e == null ? eu8Var.F(this.b) : null;
        boolean z = F != null && rect.isEmpty();
        ze6 ze6Var = this.d;
        if (ze6Var != null && !z) {
            ze6Var.b(true);
        }
        if (F != null) {
            if (z) {
                F.setVisibility(4);
            }
            this.c.a(F, rect);
            eu8Var.i0(F);
        } else if (hu8Var.c != 1 || (lu4Var = hu8Var.e) == null) {
            iu8Var = new iu8(this.b);
            this.c.a(iu8Var, rect);
            eu8Var.M(iu8Var);
        } else {
            iu8 iu8Var2 = lu4Var.m;
            lu4Var.m = null;
            lu4Var.d();
            lu4Var.m();
            if (iu8Var2 != null) {
                an.F2(iu8Var2);
            }
            this.c.a(iu8Var2, rect);
            iu8Var = iu8Var2;
        }
        this.c.bringToFront();
        this.g = iu8Var;
        this.h = F;
        hu8Var.c = (byte) 2;
        k(hu8Var);
    }

    public final void j() {
        hu8 hu8Var;
        lu4 lu4Var;
        LaunchActivity launchActivity = this.b;
        if (launchActivity == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        hu8 hu8Var2 = this.f;
        if (hu8Var2 != null) {
            if (!this.o) {
                a(hu8Var2);
            }
            k(this.f);
            return;
        }
        if (!n2h.a(launchActivity) || Settings.canDrawOverlays(this.b)) {
            hu8Var = null;
        } else {
            ArrayList arrayList = (ArrayList) this.a.c;
            int size = arrayList.size() - 1;
            while (true) {
                if (size >= 0) {
                    hu8Var = (hu8) arrayList.get(size);
                    boolean z = hu8Var.a.N() != 1;
                    eu8 eu8Var = hu8Var.a;
                    if (z && hu8Var.c == 0 && eu8Var.J() == null && eu8Var.L() && eu8Var.U()) {
                        break;
                    } else {
                        size--;
                    }
                } else {
                    hu8Var = null;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        hu8 hu8Var3 = (hu8) arrayList.get(size2);
                        boolean z2 = hu8Var3.a.N() != 1;
                        eu8 eu8Var2 = hu8Var3.a;
                        if (z2 && hu8Var3.c == 1 && eu8Var2.U() && ((lu4Var = hu8Var3.e) == null ? !(!hu8Var3.g || hu8Var3.h) : !(lu4Var.h || lu4Var.n != null)) && (hu8Var == null || eu8Var2.p() > hu8Var.a.p())) {
                            hu8Var = hu8Var3;
                        }
                    }
                    if (hu8Var == null) {
                        for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                            hu8 hu8Var4 = (hu8) arrayList.get(size3);
                            boolean z3 = hu8Var4.a.N() != 1;
                            eu8 eu8Var3 = hu8Var4.a;
                            if (z3 && hu8Var4.c == 0 && eu8Var3.a0() && eu8Var3.U() && (hu8Var == null || eu8Var3.p() > hu8Var.a.p())) {
                                hu8Var = hu8Var4;
                            }
                        }
                    }
                }
            }
        }
        this.e = hu8Var;
        if (hu8Var != null) {
            this.j = true;
            a(hu8Var);
        } else if (this.j) {
            this.j = false;
            this.n = null;
            an.c3(this.b);
        }
        h();
    }

    public final void k(hu8 hu8Var) {
        zv8 X = hu8Var != null ? hu8Var.a.X() : null;
        if (X == null) {
            h();
            return;
        }
        n97 n97Var = this.k;
        if (n97Var != null) {
            ma7 ma7Var = n97Var.a;
            ma7Var.t();
            if (ma7Var.t.a == X) {
                return;
            }
        }
        h();
        try {
            h97 h97Var = new h97(this.b, X);
            h97Var.c = "utils-pip-media-session";
            this.k = h97Var.a();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
