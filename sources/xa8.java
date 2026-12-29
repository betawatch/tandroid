// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xa8 implements q22, fd8, doa, o7, jj8, eef, s31, t18, wff, ohf, r8a, ok, bp9, vp9, j1a, fr4, sff, p5a, epa, v8a, fu5 {
    public final /* synthetic */ byte a;
    public Object b;

    public xa8(Context context) {
        boolean isEmpty;
        this.a = (byte) 29;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                z();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ic9 x;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (x = imageReceiver.x()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        x.J(0, false, false);
        nm.h3(new i15(x, b));
        zArr[0] = true;
    }

    @Override // bp9
    public final void A0(CharSequence charSequence) {
        us9 us9Var = ((ws9) this.b).K;
        if (us9Var != null) {
            bs9 bs9Var = (bs9) us9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            bs9Var.a.D4(charSequence.toString());
        }
    }

    public final void B(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // q22
    public final void B0() {
        nm.x1(((mb8) this.b).fragmentView.findFocus());
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        qq9 qq9Var = (qq9) this.b;
        qq9Var.E0(i, i2, z);
        be7 be7Var = qq9Var.S0;
        if (be7Var != null) {
            be7Var.g();
            qq9Var.S0 = null;
        }
    }

    @Override // vp9
    public final void C1(wp9 wp9Var) {
        nm0 nm0Var;
        gv9 gv9Var = (gv9) this.b;
        ev9 ev9Var = gv9Var.s;
        if (ev9Var == null || (nm0Var = gv9Var.a) == null) {
            return;
        }
        fs9 fs9Var = ((mr9) ev9Var).a;
        ArrayList arrayList = fs9Var.w3;
        long j = nm0Var.t;
        if (j != 0) {
            int i = -1;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((nm0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                    i = i2;
                }
            }
            if (i >= 0) {
                uq9 uq9Var = fs9Var.U3;
                if (uq9Var != null) {
                    uq9Var.d();
                }
                nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                ArrayList arrayList2 = nm0Var.k;
                ArrayList arrayList3 = nm0Var2.k;
                arrayList3.addAll(arrayList2);
                if (!arrayList3.isEmpty()) {
                    sh4.v(1, arrayList3);
                }
                arrayList.add(i + 1, nm0Var2);
                fs9Var.C4();
                fs9Var.j3.O(false);
                uq9 uq9Var2 = fs9Var.U3;
                if (uq9Var2 != null) {
                    uq9Var2.h();
                }
                fs9Var.post(new br9(fs9Var, nm0Var2, (byte) 26));
            }
        }
    }

    @Override // vp9
    public final void D(wp9 wp9Var, int i, int i2) {
        ev9 ev9Var;
        yje textSelectionHelper;
        gv9 gv9Var = (gv9) this.b;
        if (gv9Var.x || i == i2 || (ev9Var = gv9Var.s) == null || (textSelectionHelper = ((mr9) ev9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        wp9Var.post(new z01((Object) this, (Object) wp9Var, i2, (Object) textSelectionHelper, i, (byte) 4));
    }

    @Override // ohf
    public final int E() {
        return ((nh9) this.b).F();
    }

    @Override // bp9
    public final xje E0() {
        return (ws9) this.b;
    }

    @Override // vp9
    public final boolean F1(boolean z) {
        return false;
    }

    @Override // s31
    public final void I(t31 t31Var, d31 d31Var, e31 e31Var, px pxVar) {
        ((zn8) this.b).g(false, d31Var, e31Var, pxVar);
    }

    @Override // ohf
    public final int L() {
        nh9 nh9Var = (nh9) this.b;
        return nh9Var.n - nh9Var.B();
    }

    @Override // bp9
    public final nm0 L0() {
        return ((ws9) this.b).a;
    }

    @Override // q22
    public final boolean L1() {
        return false;
    }

    @Override // vp9
    public final boolean M(wp9 wp9Var) {
        return false;
    }

    @Override // sff
    public final void M0(boolean z, float[] fArr) {
        ((i8a) this.b).a0.d(z, fArr);
    }

    @Override // fd8
    public final void N(eae eaeVar) {
        m mVar = (m) this.b;
        mVar.M0 = eaeVar;
        mVar.P0(eaeVar.info);
    }

    @Override // o7
    public final void O() {
        kj8 kj8Var = (kj8) this.b;
        kj8Var.U.setText(fj6.M0(kj8Var.c0 ? 2131744869 : 2131744868, null));
        kj8Var.U.setIcon(kj8Var.c0 ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // ohf
    public final View R(int i) {
        return ((nh9) this.b).q(i);
    }

    @Override // sff
    public final boolean T() {
        return ((i8a) this.b).a0.i != null;
    }

    @Override // bp9
    public final void U1() {
        us9 us9Var = ((ws9) this.b).K;
        if (us9Var != null) {
            ((bs9) us9Var).a.f4();
        }
    }

    @Override // p5a
    public final sp6 X0() {
        return null;
    }

    @Override // q22
    public final boolean Z() {
        return false;
    }

    @Override // bp9
    public final boolean Z0() {
        us9 us9Var = ((ws9) this.b).K;
        return us9Var != null && ((bs9) us9Var).a.e5();
    }

    @Override // bp9, vp9
    public final void a(wp9 wp9Var) {
        switch (this.a) {
            case 16:
                us9 us9Var = ((ws9) this.b).K;
                if (us9Var != null) {
                    fs9 fs9Var = ((bs9) us9Var).a;
                    fs9Var.r4(wp9Var);
                    fs9Var.s3.L(wp9Var, true);
                    break;
                }
                break;
            default:
                ev9 ev9Var = ((gv9) this.b).s;
                if (ev9Var != null) {
                    fs9 fs9Var2 = ((mr9) ev9Var).a;
                    fs9Var2.r4(wp9Var);
                    fs9Var2.s3.L(wp9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // ohf
    public final int a0(View view) {
        return nh9.v(view) + ((ViewGroup.MarginLayoutParams) ((oh9) view.getLayoutParams())).bottomMargin;
    }

    @Override // jj8
    public final void b() {
        sj8 sj8Var = (sj8) this.b;
        sj8Var.a.k0();
        sj8Var.b.k0();
    }

    @Override // epa, wk4
    public final boolean c() {
        return !((nsa) this.b).r1;
    }

    @Override // s31
    public final void d(t31 t31Var, d31 d31Var, nt0 nt0Var, i62 i62Var) {
        ((zn8) this.b).g(true, d31Var, nt0Var, i62Var);
    }

    @Override // epa
    public final void e(String str, boolean z) {
        nsa nsaVar = (nsa) this.b;
        e eVar = nsaVar.k1;
        if (!z) {
            nsaVar.f1(str);
            return;
        }
        dz0 j = nu8.j(eVar.getParentActivity(), false, 1, null);
        j.R = str;
        j.S = false;
        CharSequence[] charSequenceArr = {fj6.M0(2131747349, "Open"), fj6.M0(2131751690, "Copy")};
        zi ziVar = new zi((Object) this, (Object) str, (byte) 13);
        j.O = charSequenceArr;
        j.N = ziVar;
        eVar.showDialog(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // fr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(gr4 gr4Var, wy2 wy2Var) {
        f2 f2Var;
        int i;
        c2a c2aVar;
        if (wy2Var instanceof f2) {
            f2Var = (f2) wy2Var;
            int i2 = f2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                f2Var.d = i2 - TLObject.FLAG_31;
                Object obj = f2Var.b;
                i = f2Var.d;
                a8f a8fVar = a8f.a;
                if (i != 0) {
                    wzh.b(obj);
                    c2a c2aVar2 = new c2a(gr4Var, f2Var.getContext());
                    try {
                        f2Var.a = c2aVar2;
                        f2Var.d = 1;
                        try {
                            Object invoke = ((lx4) this.b).invoke(c2aVar2, f2Var);
                            sz2 sz2Var = sz2.a;
                            if (invoke != sz2Var) {
                                invoke = a8fVar;
                            }
                            if (invoke == sz2Var) {
                                return sz2Var;
                            }
                            c2aVar = c2aVar2;
                        } catch (Throwable th) {
                            th = th;
                            c2aVar = c2aVar2;
                            c2aVar.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c2aVar = f2Var.a;
                    try {
                        wzh.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        c2aVar.releaseIntercepted();
                        throw th;
                    }
                }
                c2aVar.releaseIntercepted();
                return a8fVar;
            }
        }
        f2Var = new f2(this, wy2Var);
        Object obj2 = f2Var.b;
        i = f2Var.d;
        a8f a8fVar2 = a8f.a;
        if (i != 0) {
        }
        c2aVar.releaseIntercepted();
        return a8fVar2;
    }

    @Override // v8a
    public final int f0() {
        ywa ywaVar = ((zwa) this.b).r;
        if (ywaVar == null) {
            return 0;
        }
        return ywaVar.c != null ? (r0.length - 1) * ywaVar.d : ywaVar.a() - ywaVar.b();
    }

    @Override // r8a
    public final void g(float f) {
        so9 so9Var = (so9) this.b;
        dc7 dc7Var = so9Var.T;
        if (dc7Var == null) {
            return;
        }
        dc7Var.b0 = f;
        MediaController.x().f0(so9Var.T, f);
    }

    @Override // v8a
    public final CharSequence getContentDescription() {
        obf obfVar;
        zwa zwaVar = (zwa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(zwaVar.s)) {
                sb.append(zwaVar.s);
            }
            ywa ywaVar = zwaVar.r;
            if (ywaVar != null && (obfVar = ywaVar.e) != null) {
                CharSequence charSequence = (CharSequence) obfVar.h(0, Integer.valueOf(zwaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) zwaVar.r.e.h(-1, Integer.valueOf(zwaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) zwaVar.r.e.h(1, Integer.valueOf(zwaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            ug4.g(th, true);
            return zwaVar.s;
        }
    }

    @Override // vp9
    public final boolean h() {
        return false;
    }

    @Override // bp9
    public final void h1(int i, int i2) {
        uq9 uq9Var;
        us9 us9Var = ((ws9) this.b).K;
        if (us9Var == null || (uq9Var = ((bs9) us9Var).a.U3) == null) {
            return;
        }
        uq9Var.f(i, i2);
    }

    @Override // r8a
    public final void i(float f) {
        dc7 dc7Var = ((so9) this.b).T;
        if (dc7Var == null) {
            return;
        }
        dc7Var.b0 = f;
    }

    @Override // vp9
    public final void i1(Editable editable) {
        ((gv9) this.b).g();
    }

    @Override // eef
    public final void invalidate() {
        ((PhotoViewer) this.b).i0.invalidate();
    }

    @Override // ohf
    public final int j(View view) {
        return nh9.y(view) - ((ViewGroup.MarginLayoutParams) ((oh9) view.getLayoutParams())).topMargin;
    }

    @Override // q22
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override // bp9
    public final void l1() {
        us9 us9Var = ((ws9) this.b).K;
        if (us9Var != null) {
            fs9 fs9Var = ((bs9) us9Var).a;
            uq9 uq9Var = fs9Var.U3;
            if (uq9Var != null) {
                uq9Var.g();
            }
            fs9Var.s3.onContentChanged();
        }
    }

    @Override // doa
    public final boolean m0() {
        ((tg8) this.b).C0();
        return true;
    }

    @Override // epa
    public final void n(d5d d5dVar, dc7 dc7Var) {
        nsa nsaVar = (nsa) this.b;
        hz3.E0(nsaVar.k1, dc7Var, nsaVar.g1, d5dVar.site_name, d5dVar.description, d5dVar.url, d5dVar.embed_url, d5dVar.embed_width, d5dVar.embed_height, -1, false);
    }

    @Override // jj8
    public final void n0(String str) {
        ((sj8) this.b).u0(str);
    }

    @Override // v8a
    public final void o(boolean z, float f) {
        int round;
        zwa zwaVar = (zwa) this.b;
        ywa ywaVar = zwaVar.r;
        if (ywaVar == null || zwaVar.n == null) {
            return;
        }
        if (ywaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), zwaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), zwaVar.r.c.length - 1, 0);
            int[] iArr = zwaVar.r.c;
            round = Math.round(nm.Y1(Math.round(((float) (length - Math.floor(length))) * zwaVar.r.d) / zwaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((zwaVar.r.a() - zwaVar.r.b()) * f) + ywaVar.b());
        }
        int i = zwaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = zwaVar.f;
        if (i2 != round) {
            if (zwaVar.c(i2) != zwaVar.c(round)) {
                nm.c4(zwaVar.e);
            }
            zwaVar.f = round;
            zwaVar.e(round, true);
            ubf ubfVar = zwaVar.n;
            if (ubfVar != null) {
                ubfVar.a(Integer.valueOf(zwaVar.f));
            }
        }
    }

    @Override // j1a
    public final void onRejoinRequested() {
        nm.h3(new um9(this, (byte) 17));
    }

    @Override // wff
    public final void onStateChanged(boolean z, int i) {
        tw8 tw8Var = (tw8) this.b;
        yff yffVar = tw8Var.y;
        if (yffVar == null) {
            return;
        }
        boolean c0 = yffVar.c0();
        sw8 sw8Var = tw8Var.Q;
        if (c0) {
            nm.h3(sw8Var);
        } else {
            nm.r(sw8Var);
        }
    }

    @Override // j1a
    public final void onStreamChannels(ArrayList arrayList) {
        nm.h3(new po9(this, arrayList, (byte) 19));
    }

    @Override // wff
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // wff
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        uz9 uz9Var = ((tw8) this.b).x;
        if (uz9Var != null) {
            float f2 = i / i2;
            if (Math.abs(uz9Var.D0 - f2) >= 1.0E-4f) {
                uz9Var.D0 = f2;
                uz9Var.requestLayout();
            }
        }
    }

    @Override // vp9
    public final boolean p0(wp9 wp9Var) {
        return false;
    }

    @Override // p5a
    public final void q(int i) {
        koa koaVar = (koa) this.b;
        noa noaVar = koaVar.O;
        koaVar.s = i;
        if (koaVar.w != i) {
            koaVar.d.clear();
        }
        int i2 = koaVar.N;
        if (koaVar.b() != 0 || koaVar.e.e() || koaVar.M) {
            noaVar.r2.b(i2);
        } else {
            noaVar.K1.e(false, true);
        }
        koaVar.f();
        int i3 = noa.S2;
        noaVar.z0(true);
    }

    @Override // p5a
    public final boolean q1(int i) {
        return i == ((koa) this.b).r;
    }

    public final void r(gj9 gj9Var) {
        for (int i = 0; i < gj9Var.d; i++) {
            ((HashSet) this.b).add(new hja(((Integer) gj9Var.get(i)).intValue()));
        }
    }

    @Override // q22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        mb8 mb8Var = (mb8) this.b;
        if (mb8Var.getParentActivity() == null || (w22Var = mb8Var.V0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                w22Var.Y(i);
                mb8Var.Q1(i);
                return;
            }
            w22Var.W(true);
        }
        HashMap<Object, Object> selectedPhotos = mb8Var.V0.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = mb8Var.V0.s1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            bw6 bw6Var = (bw6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            nha nhaVar = new nha();
            String str = bw6Var.h;
            if (str != null) {
                nhaVar.c = str;
            } else {
                nhaVar.c = bw6Var.I;
            }
            arrayList.add(nhaVar);
            bw6Var.e();
        }
        mb8Var.R1(arrayList);
    }

    @Override // bp9
    public final void s() {
        ws9 ws9Var = (ws9) this.b;
        us9 us9Var = ws9Var.K;
        if (us9Var != null) {
            ((bs9) us9Var).a.c4(ws9Var.a);
        }
    }

    @Override // p5a
    public final sp6 t0() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05db A[Catch: ft4 | qi2 -> 0x066c, TryCatch #0 {ft4 | qi2 -> 0x066c, blocks: (B:295:0x05c1, B:296:0x05d7, B:298:0x05db, B:299:0x05de, B:301:0x05e2, B:303:0x05ec, B:305:0x05f2, B:310:0x05f7), top: B:294:0x05c1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cc7 u(c57 c57Var) {
        int i;
        rm4 rm4Var;
        rm4 rm4Var2;
        rm4 rm4Var3;
        float f;
        float f2;
        sk skVar;
        float f3;
        float f4;
        float f5;
        byte b;
        fo9[] fo9VarArr;
        qi2 qi2Var;
        ft4 e;
        ol0 ol0Var;
        int i2;
        ac3 ac3Var;
        int i3;
        jbi jbiVar;
        cc7 cc7Var;
        ArrayList arrayList;
        String str;
        int i4;
        double d;
        double abs;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        oag oagVar = (oag) this.b;
        ol0 ol0Var2 = (ol0) c57Var.c;
        if (ol0Var2 == null) {
            ol0Var2 = ((d57) c57Var.b).F();
            c57Var.c = ol0Var2;
        }
        cf3 cf3Var = new cf3((Object) ol0Var2, (byte) 1);
        int i11 = 0;
        tm4 tm4Var = new tm4(ol0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) tm4Var.d;
        int i12 = ol0Var2.b;
        int i13 = ol0Var2.a;
        int i14 = (i12 * 3) / 388;
        int i15 = 3;
        if (i14 < 3) {
            i14 = 3;
        }
        char c = 5;
        int[] iArr = new int[5];
        int i16 = i14 - 1;
        boolean z = false;
        while (true) {
            char c2 = c;
            int i17 = -1;
            i = i15;
            int i18 = 4;
            if (i16 >= i12 || z) {
                break;
            }
            int i19 = i11;
            int c3 = ol0Var2.c(i11, i16, i11);
            int i20 = i19;
            while (true) {
                if (c3 < i13) {
                    int c4 = ol0Var2.c(c3, i16, i17);
                    iArr[i19] = c4 - c3;
                    if (i19 != i18) {
                        i5 = i18;
                        i6 = i20;
                        if (c4 != i13) {
                            i7 = i19 + 1;
                            int c5 = ol0Var2.c(c4, i16, i6);
                            iArr[i7] = c5 - c4;
                            int i21 = i7 + 1;
                            c3 = c5;
                            i18 = i5;
                            i17 = -1;
                            i20 = 0;
                            i19 = i21;
                        }
                    } else if (c4 == i13) {
                        if (tm4.s(iArr) && tm4Var.w(i16, i13, iArr)) {
                            i14 = iArr[i20];
                            if (tm4Var.b) {
                                z = tm4Var.x();
                            }
                        }
                    } else if (tm4.s(iArr) && tm4Var.w(i16, c4, iArr)) {
                        if (!tm4Var.b) {
                            if (arrayList2.size() > 1) {
                                int size = arrayList2.size();
                                int i22 = i20;
                                rm4 rm4Var4 = null;
                                while (true) {
                                    if (i22 >= size) {
                                        i8 = i18;
                                        i9 = 2;
                                        i10 = i20;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i22);
                                    i22++;
                                    i8 = i18;
                                    rm4 rm4Var5 = (rm4) obj;
                                    int i23 = size;
                                    if (rm4Var5.d >= 2) {
                                        if (rm4Var4 != null) {
                                            tm4Var.b = true;
                                            i9 = 2;
                                            i10 = ((int) (Math.abs(rm4Var4.a - rm4Var5.a) - Math.abs(rm4Var4.b - rm4Var5.b))) / 2;
                                            break;
                                        }
                                        rm4Var4 = rm4Var5;
                                    }
                                    i18 = i8;
                                    size = i23;
                                }
                            } else {
                                i8 = i18;
                                i10 = i20;
                                i9 = 2;
                            }
                            if (i10 > iArr[i9]) {
                                i16 += (i10 - r9) - 2;
                                i14 = i9;
                                break;
                            }
                        } else {
                            z = tm4Var.x();
                            i8 = i18;
                            i9 = 2;
                        }
                        int i24 = i20;
                        i19 = i24;
                        i20 = i19;
                        i14 = i9;
                        i18 = i8;
                        i17 = -1;
                        c3 = ol0Var2.c(c4, i16, i24);
                    } else {
                        i5 = i18;
                        i6 = i20;
                        iArr[i6] = iArr[2];
                        iArr[1] = iArr[i];
                        iArr[2] = iArr[i5];
                        i7 = i;
                        int c52 = ol0Var2.c(c4, i16, i6);
                        iArr[i7] = c52 - c4;
                        int i212 = i7 + 1;
                        c3 = c52;
                        i18 = i5;
                        i17 = -1;
                        i20 = 0;
                        i19 = i212;
                    }
                }
            }
            i16 += i14;
            c = c2;
            i15 = i;
            i11 = 0;
        }
        int size2 = arrayList2.size();
        if (size2 < i) {
            throw nw7.a();
        }
        int size3 = arrayList2.size();
        int i25 = 0;
        int i26 = 0;
        while (i26 < size3) {
            Object obj2 = arrayList2.get(i26);
            i26++;
            if (((rm4) obj2).d >= 2) {
                i25++;
            }
        }
        if (i25 >= 3 || size2 > 25) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((rm4) it.next()).d < 2) {
                    it.remove();
                }
            }
        }
        Collections.sort(arrayList2, tm4.f);
        rm4[] rm4VarArr = new rm4[3];
        int i27 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i28 = 2; i27 < arrayList2.size() - i28; i28 = 2) {
            rm4 rm4Var6 = (rm4) arrayList2.get(i27);
            float f6 = rm4Var6.c;
            i27++;
            int i29 = i27;
            while (i29 < arrayList2.size() - 1) {
                rm4 rm4Var7 = (rm4) arrayList2.get(i29);
                double Q = tm4.Q(rm4Var6, rm4Var7);
                i29++;
                for (int i30 = i29; i30 < arrayList2.size(); i30++) {
                    rm4 rm4Var8 = (rm4) arrayList2.get(i30);
                    if (rm4Var8.c <= 1.4f * f6) {
                        double Q2 = tm4.Q(rm4Var7, rm4Var8);
                        double Q3 = tm4.Q(rm4Var6, rm4Var8);
                        if (Q < Q2) {
                            if (Q2 <= Q3) {
                                Q3 = Q2;
                                Q2 = Q3;
                            } else if (Q >= Q3) {
                                d = Q3;
                                Q3 = Q;
                                abs = Math.abs(Q2 - (d * 2.0d)) + Math.abs(Q2 - (Q3 * 2.0d));
                                if (abs >= d2) {
                                    rm4VarArr[0] = rm4Var6;
                                    rm4VarArr[1] = rm4Var7;
                                    rm4VarArr[2] = rm4Var8;
                                    d2 = abs;
                                }
                            }
                            d = Q;
                            abs = Math.abs(Q2 - (d * 2.0d)) + Math.abs(Q2 - (Q3 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (Q2 < Q3) {
                                d = Q2;
                                if (Q < Q3) {
                                    Q2 = Q3;
                                    Q3 = Q;
                                    abs = Math.abs(Q2 - (d * 2.0d)) + Math.abs(Q2 - (Q3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = Q3;
                                Q3 = Q2;
                            }
                            Q2 = Q;
                            abs = Math.abs(Q2 - (d * 2.0d)) + Math.abs(Q2 - (Q3 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw nw7.a();
        }
        float a = fo9.a(rm4VarArr[0], rm4VarArr[1]);
        float a2 = fo9.a(rm4VarArr[1], rm4VarArr[2]);
        float a3 = fo9.a(rm4VarArr[0], rm4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            rm4Var = rm4VarArr[0];
            rm4Var2 = rm4VarArr[1];
            rm4Var3 = rm4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            rm4Var = rm4VarArr[2];
            rm4Var2 = rm4VarArr[0];
            rm4Var3 = rm4VarArr[1];
        } else {
            rm4Var = rm4VarArr[1];
            rm4Var2 = rm4VarArr[0];
            rm4Var3 = rm4VarArr[2];
        }
        float f7 = rm4Var.a;
        float f8 = rm4Var.b;
        if (y69.d(rm4Var2.a, f7, rm4Var3.b - f8, (rm4Var2.b - f8) * (rm4Var3.a - f7)) < 0.0f) {
            rm4 rm4Var9 = rm4Var3;
            rm4Var3 = rm4Var2;
            rm4Var2 = rm4Var9;
        }
        rm4VarArr[0] = rm4Var2;
        rm4VarArr[1] = rm4Var;
        rm4VarArr[2] = rm4Var3;
        float p = cf3Var.p(rm4Var, rm4Var3);
        float f9 = rm4Var.a;
        float f10 = rm4Var3.b;
        float f11 = rm4Var3.a;
        float p2 = cf3Var.p(rm4Var, rm4Var2);
        float f12 = rm4Var2.b;
        float f13 = rm4Var2.a;
        float f14 = (p2 + p) / 2.0f;
        if (Float.isNaN(f14) || f14 < 1.0f) {
            throw nw7.a();
        }
        float a4 = fo9.a(rm4Var, rm4Var3) / f14;
        int i31 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = fo9.a(rm4Var, rm4Var2) / f14;
        int i32 = (((int) (a5 + (a5 >= 0.0f ? 0.5f : -0.5f))) + i31) / 2;
        int i33 = i32 + 7;
        int i34 = i33 & 3;
        if (i34 == 0) {
            i33 = i32 + 8;
        } else if (i34 == 2) {
            i33 = i32 + 6;
        } else if (i34 == 3) {
            i33 = i32 + 5;
        }
        int i35 = i33;
        int[] iArr2 = fdf.e;
        if (i35 % 4 != 1) {
            throw ft4.a();
        }
        try {
            fdf c6 = fdf.c((i35 - 17) / 4);
            int i36 = (c6.a << 2) + 10;
            if (c6.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i36);
                int z2 = (int) sh4.z(f15, f9, f17, f9);
                int z3 = (int) sh4.z(f16, f8, f17, f8);
                f = f9;
                for (int i37 = 4; i37 <= 16; i37 <<= 1) {
                    try {
                        skVar = cf3Var.r(f14, i37, z2, z3);
                        break;
                    } catch (nw7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            skVar = null;
            float f18 = i35 - 3.5f;
            if (skVar != null) {
                f3 = skVar.a;
                f4 = skVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = rm4Var.a;
            float f21 = rm4Var.b;
            float f22 = rm4Var3.a;
            float f23 = rm4Var3.b;
            float f24 = rm4Var2.a;
            float f25 = rm4Var2.b;
            hh8 a6 = hh8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            sk skVar2 = skVar;
            float f26 = a6.e;
            float f27 = a6.i;
            float f28 = f26 * f27;
            float f29 = a6.f;
            float f30 = a6.h;
            float f31 = f28 - (f29 * f30);
            float f32 = a6.g;
            float f33 = f29 * f32;
            float f34 = a6.d;
            float f35 = f33 - (f34 * f27);
            float f36 = (f34 * f30) - (f26 * f32);
            float f37 = a6.c;
            float f38 = f37 * f30;
            float f39 = a6.b;
            float f40 = f38 - (f39 * f27);
            float f41 = a6.a;
            float f42 = (f27 * f41) - (f37 * f32);
            float f43 = (f32 * f39) - (f30 * f41);
            float f44 = (f39 * f29) - (f37 * f26);
            float f45 = (f37 * f34) - (f29 * f41);
            float f46 = (f41 * f26) - (f39 * f34);
            hh8 a7 = hh8.a(f20, f21, f22, f23, f3, f19, f24, f25);
            float f47 = a7.a;
            float f48 = a7.d;
            float f49 = a7.g;
            float f50 = (f49 * f44) + (f48 * f40) + (f47 * f31);
            float f51 = (f49 * f45) + (f48 * f42) + (f47 * f35);
            float f52 = (f49 * f46) + (f48 * f43) + (f47 * f36);
            float f53 = a7.b;
            float f54 = a7.e;
            float f55 = a7.h;
            float f56 = (f55 * f44) + (f54 * f40) + (f53 * f31);
            float f57 = (f55 * f45) + (f54 * f42) + (f53 * f35);
            float f58 = (f55 * f46) + (f54 * f43) + (f53 * f36);
            float f59 = a7.c;
            float f60 = a7.f;
            float f61 = a7.i;
            float f62 = (f44 * f61) + (f40 * f60) + (f31 * f59);
            float f63 = (f45 * f61) + (f42 * f60) + (f35 * f59);
            float f64 = (f61 * f46) + (f60 * f43) + (f59 * f36);
            if (i35 <= 0 || i35 <= 0) {
                throw nw7.a();
            }
            ol0 ol0Var3 = new ol0(i35, i35);
            int[] iArr3 = ol0Var3.d;
            int i38 = ol0Var3.c;
            int i39 = i35 << 1;
            rm4 rm4Var10 = rm4Var;
            float[] fArr = new float[i39];
            int i40 = 0;
            while (i40 < i35) {
                int i41 = i35;
                float f65 = i40 + 0.5f;
                float f66 = (f51 * f65) + f52;
                int i42 = i40;
                float f67 = (f57 * f65) + f58;
                float f68 = (f63 * f65) + f64;
                rm4 rm4Var11 = rm4Var2;
                int i43 = i39 - 1;
                rm4 rm4Var12 = rm4Var3;
                float f69 = f52;
                float f70 = 0.5f;
                int i44 = 0;
                while (i44 < i43) {
                    int i45 = i44;
                    float f71 = 1.0f / ((f62 * f70) + f68);
                    fArr[i45] = mob.A(f50, f70, f66, f71);
                    fArr[i45 + 1] = mob.A(f56, f70, f67, f71);
                    i44 = i45 + 2;
                    f70 += 1.0f;
                }
                int i46 = ol0Var2.b;
                int i47 = 0;
                boolean z4 = true;
                while (i47 < i43 && z4) {
                    int i48 = (int) fArr[i47];
                    int i49 = i47 + 1;
                    int i50 = i47;
                    int i51 = (int) fArr[i49];
                    int i52 = i43;
                    if (i48 < -1 || i48 > i13 || i51 < -1 || i51 > i46) {
                        throw nw7.a();
                    }
                    if (i48 == -1) {
                        fArr[i50] = 0.0f;
                    } else if (i48 == i13) {
                        fArr[i50] = i13 - 1;
                    } else {
                        z4 = false;
                        if (i51 != -1) {
                            fArr[i49] = 0.0f;
                        } else if (i51 == i46) {
                            fArr[i49] = i46 - 1;
                        } else {
                            i47 = i50 + 2;
                            i43 = i52;
                        }
                        z4 = true;
                        i47 = i50 + 2;
                        i43 = i52;
                    }
                    z4 = true;
                    if (i51 != -1) {
                    }
                    z4 = true;
                    i47 = i50 + 2;
                    i43 = i52;
                }
                int i53 = i39 - 2;
                boolean z5 = true;
                while (i53 >= 0 && z5) {
                    int i54 = (int) fArr[i53];
                    int i55 = i53 + 1;
                    int i56 = (int) fArr[i55];
                    int i57 = i53;
                    if (i54 < -1 || i54 > i13 || i56 < -1 || i56 > i46) {
                        throw nw7.a();
                    }
                    if (i54 == -1) {
                        fArr[i57] = 0.0f;
                    } else if (i54 == i13) {
                        fArr[i57] = i13 - 1;
                    } else {
                        z5 = false;
                        if (i56 != -1) {
                            fArr[i55] = 0.0f;
                        } else if (i56 == i46) {
                            fArr[i55] = i46 - 1;
                        } else {
                            i53 = i57 - 2;
                        }
                        z5 = true;
                        i53 = i57 - 2;
                    }
                    z5 = true;
                    if (i56 != -1) {
                    }
                    z5 = true;
                    i53 = i57 - 2;
                }
                int i58 = i42 * i38;
                int i59 = 0;
                int i60 = 0;
                int i61 = 0;
                while (i59 < i39) {
                    try {
                        int i62 = i39;
                        if (ol0Var2.b((int) fArr[i59], (int) fArr[i59 + 1])) {
                            i60 |= 1 << i61;
                        }
                        if ((i61 & 31) == 31) {
                            iArr3[(i61 >>> 5) + i58] = i60;
                            i60 = 0;
                        }
                        i59 += 2;
                        i61++;
                        i39 = i62;
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw nw7.a();
                    }
                }
                int i63 = i39;
                if (i60 != 0) {
                    iArr3[i58 + ((i41 - 1) >>> 5)] = i60;
                }
                i40 = i42 + 1;
                i35 = i41;
                rm4Var2 = rm4Var11;
                rm4Var3 = rm4Var12;
                f52 = f69;
                i39 = i63;
            }
            rm4 rm4Var13 = rm4Var2;
            rm4 rm4Var14 = rm4Var3;
            if (skVar2 == null) {
                b = 3;
                fo9VarArr = new fo9[]{rm4Var13, rm4Var10, rm4Var14};
            } else {
                b = 3;
                fo9VarArr = new fo9[]{rm4Var13, rm4Var10, rm4Var14, skVar2};
            }
            fo9[] fo9VarArr2 = fo9VarArr;
            tm4 tm4Var2 = new tm4(ol0Var3, b);
            try {
                ac3Var = oagVar.h1(tm4Var2);
            } catch (ft4 e2) {
                e = e2;
                qi2Var = null;
                try {
                    tm4Var2.I();
                    tm4Var2.d = null;
                    tm4Var2.e = null;
                    tm4Var2.b = true;
                    tm4Var2.H();
                    tm4Var2.G();
                    ol0Var = (ol0) tm4Var2.c;
                    i2 = 0;
                    while (i2 < ol0Var.a) {
                        int i64 = i2 + 1;
                        for (int i65 = i64; i65 < ol0Var.b; i65++) {
                            if (ol0Var.b(i2, i65) != ol0Var.b(i65, i2)) {
                                ol0Var.a(i65, i2);
                                ol0Var.a(i2, i65);
                            }
                        }
                        i2 = i64;
                    }
                    ac3 h1 = oagVar.h1(tm4Var2);
                    h1.e = new jbi((byte) 25);
                    ac3Var = h1;
                    i3 = ac3Var.f;
                    jbiVar = ac3Var.e;
                    if (jbiVar != null) {
                    }
                    cc7Var = new cc7(ac3Var.a, fo9VarArr2);
                    arrayList = ac3Var.b;
                    if (arrayList != null) {
                    }
                    str = ac3Var.c;
                    if (str != null) {
                    }
                    if (i3 >= 0) {
                        cc7Var.P(eo9.d, Integer.valueOf(i4));
                        cc7Var.P(eo9.e, Integer.valueOf(i3));
                    }
                    cc7Var.P(eo9.c, ac3Var.d);
                    cc7Var.P(eo9.f, "]Q" + ((int) ac3Var.h));
                    return cc7Var;
                } catch (ft4 | qi2 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw qi2Var;
                }
            } catch (qi2 e3) {
                qi2Var = e3;
                e = null;
                tm4Var2.I();
                tm4Var2.d = null;
                tm4Var2.e = null;
                tm4Var2.b = true;
                tm4Var2.H();
                tm4Var2.G();
                ol0Var = (ol0) tm4Var2.c;
                i2 = 0;
                while (i2 < ol0Var.a) {
                }
                ac3 h12 = oagVar.h1(tm4Var2);
                h12.e = new jbi((byte) 25);
                ac3Var = h12;
                i3 = ac3Var.f;
                jbiVar = ac3Var.e;
                if (jbiVar != null) {
                }
                cc7Var = new cc7(ac3Var.a, fo9VarArr2);
                arrayList = ac3Var.b;
                if (arrayList != null) {
                }
                str = ac3Var.c;
                if (str != null) {
                }
                if (i3 >= 0) {
                }
                cc7Var.P(eo9.c, ac3Var.d);
                cc7Var.P(eo9.f, "]Q" + ((int) ac3Var.h));
                return cc7Var;
            }
            i3 = ac3Var.f;
            jbiVar = ac3Var.e;
            if (jbiVar != null) {
                jbiVar.getClass();
                if (fo9VarArr2.length >= 3) {
                    fo9 fo9Var = fo9VarArr2[0];
                    fo9VarArr2[0] = fo9VarArr2[2];
                    fo9VarArr2[2] = fo9Var;
                }
            }
            cc7Var = new cc7(ac3Var.a, fo9VarArr2);
            arrayList = ac3Var.b;
            if (arrayList != null) {
                cc7Var.P(eo9.a, arrayList);
            }
            str = ac3Var.c;
            if (str != null) {
                cc7Var.P(eo9.b, str);
            }
            if (i3 >= 0 && (i4 = ac3Var.g) >= 0) {
                cc7Var.P(eo9.d, Integer.valueOf(i4));
                cc7Var.P(eo9.e, Integer.valueOf(i3));
            }
            cc7Var.P(eo9.c, ac3Var.d);
            cc7Var.P(eo9.f, "]Q" + ((int) ac3Var.h));
            return cc7Var;
        } catch (IllegalArgumentException unused4) {
            throw ft4.a();
        }
    }

    @Override // fd8
    public final boolean v(String str, String str2, boolean z, e8c e8cVar, tkc tkcVar) {
        return false;
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        ns8 ns8Var = (ns8) this.b;
        ex5 g = b4gVar.a.g(519);
        ns8Var.r = g;
        ns8Var.d.setPadding(g.a, g.b, g.c, g.d);
        ns8Var.c.requestLayout();
        return b4g.b;
    }

    public final synchronized void z() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override // bp9
    public final yje z0() {
        us9 us9Var = ((ws9) this.b).K;
        if (us9Var != null) {
            return ((bs9) us9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override // wff
    public final void onRenderedFirstFrame() {
    }

    @Override // doa
    public final void G() {
    }

    @Override // o7
    public final void m() {
    }

    @Override // q22
    public final void o0() {
    }

    @Override // vp9
    public final void q0() {
    }

    @Override // fd8
    public final void t() {
    }

    @Override // v8a
    public final void y() {
    }

    @Override // p5a
    public final void H1(ArrayList arrayList) {
    }

    @Override // vp9
    public final void I0(CharSequence charSequence) {
    }

    @Override // q22
    public final void K0(Object obj) {
    }

    @Override // q22
    public final void V(k2d k2dVar) {
    }

    @Override // wff
    public final void onRenderedFirstFrame(al alVar) {
    }

    @Override // wff
    public final void onSeekFinished(al alVar) {
    }

    @Override // wff
    public final void onSeekStarted(al alVar) {
    }

    @Override // wff
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // fd8
    public final void w(j6d j6dVar) {
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
    }

    @Override // wff
    public final void onError(yff yffVar, Exception exc) {
    }

    @Override // vp9
    public final void x(int i, int i2) {
    }

    public /* synthetic */ xa8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xa8(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = new HashSet();
                break;
            default:
                this.b = new oag((byte) 25);
                break;
        }
    }

    public /* synthetic */ xa8(byte b, boolean z) {
        this.a = b;
    }

    public xa8(ArrayList arrayList) {
        this.a = (byte) 27;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // q22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
