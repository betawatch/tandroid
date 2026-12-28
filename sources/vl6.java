// default package

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl6 implements re, kc4, po4, igb, c47, nv2, u57, r57, NativeLifecycleLock.NativeDisposer, af9, ok, gp7, mr6, b8f, du5, u3a, c4f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vl6(nha nhaVar) {
        this.a = (byte) 7;
        Bundle bundle = Bundle.EMPTY;
        this.b = nhaVar;
    }

    @Override // du5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null) {
            musicPlayerService.a(xa7Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        gd7 gd7Var = (gd7) this.b;
        if (z) {
            long j = i;
            if (gd7Var.v1 != j) {
                gd7Var.v1 = j;
                gd7Var.p1.setText(gd7.B0(j));
            }
            gd7Var.A0(true);
        }
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                fq6 fq6Var = (fq6) obj;
                fq6Var.setScaleX(nm.V1(1.0f, 1.019f, f));
                fq6Var.setScaleY(nm.V1(1.0f, 1.019f, f));
                break;
            default:
                ((zs6) obj).k0();
                break;
        }
    }

    @Override // u3a
    public final xo6 L0() {
        return null;
    }

    @Override // c4f
    public final void W() {
        bjb bjbVar = (bjb) this.b;
        TextView textView = bjbVar.U0;
        boolean a = bjbVar.h0.a();
        ImageView imageView = bjbVar.R0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // kc4
    public final void a0(float f, int i) {
        byte b = this.a;
    }

    @Override // nv2
    public final void accept(Object obj) {
        ((ap8) obj).c((zn8) this.b);
    }

    @Override // gp7
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // c47
    public final void c(b37 b37Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                Bundle bundle = Bundle.EMPTY;
                b37Var.a(i, (nha) obj);
                break;
            default:
                b37Var.f(i, (lo8) obj);
                break;
        }
    }

    @Override // r57
    public final void d(ap8 ap8Var, c37 c37Var) {
        ((nv2) this.b).accept(ap8Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                ((MediaSource) obj).lambda$dispose$2(j);
                break;
            default:
                ((MediaStream) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // mr6
    public final Object e(Object obj, Object obj2) {
        return zqh.b((List) ((Collection) obj2), new ir6(((tp7) this.b).f, obj));
    }

    @Override // af9
    public final boolean f(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                final dd7 dd7Var = (dd7) obj;
                if (i >= dd7Var.M && i < dd7Var.N) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final xa7 xa7Var = (xa7) dd7Var.y.get(i - dd7Var.M);
                    final long E0 = xa7.E0(xa7Var.k);
                    final boolean D = fj3.D(E0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dd7Var.getResourceProvider(), dd7Var.getParentActivity());
                    if (xa7Var.J4()) {
                        arrayList.add(ki6.M0(D ? 2131747351 : 2131747376, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        h50.t(null, 2131742996, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = nm.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: zc7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            xa7 xa7Var2 = xa7Var;
                            boolean J4 = xa7Var2.J4();
                            e eVar = dd7.this;
                            boolean z = D;
                            long j = E0;
                            if (J4) {
                                eVar.presentFragment(z ? ProfileActivity.m3(j) : yv1.ra(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", xa7Var2.j1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new yv1(bundle));
                            }
                        }
                    };
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.T = charSequenceArr;
                    zeVar.U = iArr;
                    zeVar.Q = onClickListener;
                    dd7Var.showDialog(zeVar);
                    break;
                }
                break;
            default:
                py7 py7Var = (py7) obj;
                if (view instanceof oy7) {
                    oy7 oy7Var = (oy7) view;
                    py7Var.k0(oy7Var.e);
                    oy7Var.performHapticFeedback(0);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // igb
    public final Bitmap g(BitmapFactory.Options options) {
        uu6 uu6Var = (uu6) this.b;
        String str = uu6Var.i;
        if (str == null) {
            str = uu6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // u57
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                r57 r57Var = (r57) obj;
                if (d47Var.i()) {
                    return su5.b;
                }
                d47Var.t();
                r57Var.d(d47Var.t, c37Var);
                x57.W(d47Var, c37Var, i, new mia(0));
                return su5.b;
            default:
                return d47Var.o(c37Var, dv5.u((nz6) obj), -1, -9223372036854775807L);
        }
    }

    @Override // po4
    public final void i(float f) {
        wt6 wt6Var = (wt6) this.b;
        abf abfVar = wt6Var.i1.b;
        if (abfVar.f != f) {
            abfVar.f = f;
            abfVar.c(false);
        }
        wt6Var.G0(wt6Var.g0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 19:
                tib tibVar = (tib) obj3;
                d3f d3fVar = (d3f) obj;
                int i2 = d3fVar.d;
                kgb kgbVar = (kgb) d3fVar.H;
                tibVar.d(false, true);
                xjb xjbVar = tibVar.S;
                if (kgbVar != xjbVar.O1 && !xjbVar.b2) {
                    xjbVar.h1.setSelected(i2);
                    xjbVar.b2 = true;
                    sk7 sk7Var = new sk7((Object) xjbVar, i2, (byte) 27);
                    bjb bjbVar = xjbVar.z1;
                    kgb kgbVar2 = xjbVar.O1;
                    if (bjbVar != null && kgbVar2 != null) {
                        if (bjbVar.l0()) {
                            kgbVar2.f();
                            Utilities.g.b(new fea(xjbVar, bjbVar, kgbVar2.i0, kgbVar2.j0, kgbVar2, bjbVar.s0.getPainting().E, bjbVar.l0(), sk7Var, (byte) 2));
                            break;
                        } else {
                            sk7Var.run();
                            break;
                        }
                    } else {
                        sk7Var.run();
                        break;
                    }
                }
                break;
            case 27:
                q28 q28Var = (q28) obj3;
                d3f d3fVar2 = (d3f) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = d3fVar2.d;
                if (i3 == -1) {
                    boolean z = !q28Var.d;
                    q28Var.d = z;
                    ((xfe) view).setChecked(z);
                    q28Var.a.j3.O(true);
                    q28Var.i0(true);
                    break;
                } else if (i3 == -2) {
                    boe boeVar = new boe(null);
                    boeVar.n = q28Var.n;
                    boeVar.c = new aa5((Object) q28Var, (Object) view, (byte) 19);
                    q28Var.presentFragment(boeVar);
                    break;
                } else if (d3fVar2.a == 5 && i3 >= 0 && i3 < q28Var.f.length) {
                    if (!ki6.a0 ? floatValue < view.getMeasuredWidth() - nm.M(76.0f) : floatValue > nm.M(76.0f)) {
                        int i4 = (d3fVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < q28Var.f[i4].size(); i6++) {
                            if (((p28) q28Var.f[i4].get(i6)).b > i5) {
                                i5 = ((p28) q28Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (d3fVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < q28Var.f[i7].size(); i9++) {
                            if (((p28) q28Var.f[i7].get(i9)).a < i8) {
                                i8 = ((p28) q28Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = d3fVar2.m;
                        ArrayList arrayList = q28Var.f[d3fVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = q28Var.f[i12];
                            if (arrayList2 != null) {
                                i11 = Math.max(1, arrayList2.size()) + i11;
                            }
                        }
                        s28 s28Var = new s28(charSequence, arrayList, max, i10, 28 - i11);
                        s28Var.f = new su7(q28Var, (byte) 9);
                        s28Var.h = new wu7(q28Var, d3fVar2, (byte) 12);
                        q28Var.presentFragment(s28Var);
                        break;
                    } else {
                        if (q28Var.f[d3fVar2.d].isEmpty()) {
                            ((kx7) view).setChecked(true);
                            q28Var.f[d3fVar2.d].add(new p28(0, 1439));
                            q28Var.h0(d3fVar2.d);
                        } else {
                            q28Var.f[d3fVar2.d].clear();
                            ((kx7) view).setChecked(false);
                        }
                        ((kx7) view).setValue(q28.l0(q28Var.f[d3fVar2.d]));
                        q28Var.i0(true);
                        break;
                    }
                }
                break;
            default:
                final s28 s28Var2 = (s28) obj3;
                d3f d3fVar3 = (d3f) obj;
                final View view2 = (View) obj2;
                int i13 = s28Var2.c;
                int i14 = s28Var2.d;
                ArrayList arrayList3 = s28Var2.b;
                int i15 = d3fVar3.d;
                if (i15 == -1) {
                    s28Var2.r = !s28Var2.r;
                    arrayList3.clear();
                    if (s28Var2.r) {
                        arrayList3.add(new p28(0, 1439));
                    }
                    xfe xfeVar = (xfe) view2;
                    boolean z2 = s28Var2.r;
                    d3fVar3.e = z2;
                    xfeVar.setChecked(z2);
                    boolean z3 = s28Var2.r;
                    xfeVar.b(aje.v0(null, z3 ? aje.Z5 : aje.Y5, false), z3);
                    s28Var2.n.j3.O(true);
                    su7 su7Var = s28Var2.f;
                    if (su7Var != null) {
                        su7Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || s28Var2.h0()) {
                        if (s28Var2.h0()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new p28(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((p28) h50.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new p28(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    su7 su7Var2 = s28Var2.f;
                    if (su7Var2 != null) {
                        su7Var2.run();
                    }
                    s28Var2.n.j3.O(true);
                    break;
                } else if (d3fVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    p28 p28Var = i17 >= 0 ? (p28) arrayList3.get(i17) : null;
                    final p28 p28Var2 = (p28) arrayList3.get(i);
                    int i18 = i + 1;
                    p28 p28Var3 = i18 < arrayList3.size() ? (p28) arrayList3.get(i18) : null;
                    int i19 = d3fVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = s28Var2.getParentActivity();
                        String M0 = ki6.M0(2131752693, null);
                        int i20 = p28Var2.a;
                        if (p28Var != null) {
                            i13 = p28Var.b + 1;
                        }
                        int i21 = p28Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        qk.U(parentActivity, M0, i20, i13, i21, new d8f() { // from class: r28
                            @Override // d8f
                            public final void a(Object obj4) {
                                byte b3 = objArr2;
                                p28 p28Var4 = p28Var2;
                                View view3 = view2;
                                s28 s28Var3 = s28Var2;
                                Integer num = (Integer) obj4;
                                switch (b3) {
                                    case 0:
                                        boolean i0 = s28Var3.i0();
                                        int intValue = num.intValue();
                                        p28Var4.a = intValue;
                                        ((tfe) view3).w(p28.a(intValue), true);
                                        if (i0 != s28Var3.i0()) {
                                            s28Var3.n.j3.O(true);
                                        }
                                        su7 su7Var3 = s28Var3.f;
                                        if (su7Var3 != null) {
                                            su7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean i02 = s28Var3.i0();
                                        int intValue2 = num.intValue();
                                        p28Var4.b = intValue2;
                                        ((tfe) view3).w(p28.a(intValue2), true);
                                        if (i02 != s28Var3.i0()) {
                                            s28Var3.n.j3.O(true);
                                        }
                                        su7 su7Var4 = s28Var3.f;
                                        if (su7Var4 != null) {
                                            su7Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = s28Var2.getParentActivity();
                        String M02 = ki6.M0(2131752699, null);
                        int i22 = p28Var2.b;
                        int i23 = p28Var2.a + 1;
                        if (p28Var3 != null) {
                            i14 = p28Var3.a - 1;
                        }
                        qk.U(parentActivity2, M02, i22, i23, i14, new d8f() { // from class: r28
                            @Override // d8f
                            public final void a(Object obj4) {
                                byte b3 = b2;
                                p28 p28Var4 = p28Var2;
                                View view3 = view2;
                                s28 s28Var3 = s28Var2;
                                Integer num = (Integer) obj4;
                                switch (b3) {
                                    case 0:
                                        boolean i0 = s28Var3.i0();
                                        int intValue = num.intValue();
                                        p28Var4.a = intValue;
                                        ((tfe) view3).w(p28.a(intValue), true);
                                        if (i0 != s28Var3.i0()) {
                                            s28Var3.n.j3.O(true);
                                        }
                                        su7 su7Var3 = s28Var3.f;
                                        if (su7Var3 != null) {
                                            su7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean i02 = s28Var3.i0();
                                        int intValue2 = num.intValue();
                                        p28Var4.b = intValue2;
                                        ((tfe) view3).w(p28.a(intValue2), true);
                                        if (i02 != s28Var3.i0()) {
                                            s28Var3.n.j3.O(true);
                                        }
                                        su7 su7Var4 = s28Var3.f;
                                        if (su7Var4 != null) {
                                            su7Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 2) {
                        arrayList3.remove(i);
                        if (arrayList3.isEmpty()) {
                            arrayList3.add(new p28(0, 1439));
                        }
                        s28Var2.n.j3.O(true);
                        su7 su7Var3 = s28Var2.f;
                        if (su7Var3 != null) {
                            su7Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // u3a
    public final boolean l1(int i) {
        return true;
    }

    @Override // u3a
    public final void q(int i) {
        hy7 hy7Var = (hy7) this.b;
        if (hy7Var.f == null && !hy7Var.h.e()) {
            hy7Var.n.c.c();
        }
        hy7Var.f();
    }

    @Override // u3a
    public final xo6 r0() {
        return null;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        int i2;
        vu9 vu9Var;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm6 bm6Var = (bm6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", bm6Var.M);
                bundle.putString("ephone", bm6Var.N);
                bundle.putString("phoneFormated", bm6Var.P);
                yod yodVar = new yod();
                yodVar.phone_number = bm6Var.P;
                yodVar.phone_code_hash = bm6Var.Q;
                bm6Var.d0.getConnectionsManager().sendRequest(yodVar, new sl6(bm6Var, bundle, yodVar, b3), 10);
                break;
            case 1:
                jm6 jm6Var = (jm6) obj;
                jm6Var.H.f2(jm6Var.s, jm6Var.w, jm6Var.x);
                break;
            case 2:
                cn6 cn6Var = (cn6) obj;
                po6 po6Var = cn6Var.K;
                po6Var.R1(0, true);
                dkd dkdVar = new dkd();
                dkdVar.reason = "Forgot password";
                i2 = ((e) po6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(dkdVar, new wj5(cn6Var, (byte) 4), 10);
                break;
            case 24:
                ((jy7) obj).run();
                break;
            default:
                py7 py7Var = ((my7) obj).b;
                SparseArray sparseArray = py7Var.M;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    ny7 ny7Var = (ny7) sparseArray.valueAt(i3);
                    TLRPC.Document document = ny7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        uu9 uu9Var = py7Var.getMediaDataController().D0;
                        TLRPC.Document document2 = ny7Var.e;
                        ArrayList arrayList2 = uu9Var.e;
                        if (document2 != null) {
                            if (!uu9Var.f) {
                                uu9Var.f(true);
                                uu9Var.f = true;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList2.size()) {
                                    if (((tu9) arrayList2.get(i4)).a == null || ((tu9) arrayList2.get(i4)).a.id != document2.id) {
                                        i4++;
                                    } else {
                                        arrayList2.remove(i4);
                                    }
                                }
                            }
                        }
                    }
                    if (ny7Var.g != null && (vu9Var = (vu9) py7Var.getMediaDataController().d0.get(ny7Var.g)) != null) {
                        vu9Var.c = true;
                        vu9Var.a();
                        int i5 = vu9Var.a;
                        og4 I = og4.I(i5);
                        String str = vu9Var.b;
                        I.b(str, false);
                        sy6.e0(i5).l1(str, null, true);
                    }
                    if (ny7Var == py7Var.K) {
                        py7Var.Q = null;
                        py7Var.K = (ny7) py7Var.b.get(0);
                        py7Var.L = true;
                    }
                    py7Var.a.remove(ny7Var);
                    py7Var.c.remove(ny7Var);
                }
                py7Var.getMediaDataController().D0.h();
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i6);
                    cmd cmdVar = new cmd();
                    i3c i3cVar = new i3c(b2);
                    cmdVar.id = i3cVar;
                    i3cVar.id = document3.id;
                    i3cVar.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    i3cVar.file_reference = bArr;
                    if (bArr == null) {
                        i3cVar.file_reference = new byte[0];
                    }
                    cmdVar.unsave = true;
                    py7Var.getConnectionsManager().sendRequest(cmdVar, new ag1((byte) 2));
                }
                py7Var.l0();
                py7Var.q0();
                py7Var.e.f();
                zeVar.dismiss();
                break;
        }
    }

    public /* synthetic */ vl6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // u3a
    public final void F1(ArrayList arrayList) {
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
    }

    private final void a(float f, int i) {
    }

    private final void k(float f, int i) {
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
    }
}
