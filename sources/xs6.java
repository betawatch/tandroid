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
import org.telegram.tgnet.tl.TL_map;
import org.telegram.tlgen.TLMethod_account_deleteAccount_layer142;
import org.telegram.tlgen.TLMethod_account_saveRingtone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs6 implements we, hg4, ay6, ts4, zrb, hb7, ny2, zc7, wc7, NativeLifecycleLock.NativeDisposer, ko9, cl, ow7, ry6, iyc, b06, vda, p78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xs6(dsa dsaVar) {
        this.a = (byte) 7;
        Bundle bundle = Bundle.EMPTY;
        this.b = dsaVar;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        tk7 tk7Var = (tk7) this.b;
        if (z) {
            long j = i;
            if (tk7Var.v1 != j) {
                tk7Var.v1 = j;
                tk7Var.p1.setText(tk7.B0(j));
            }
            tk7Var.A0(true);
        }
    }

    @Override // vda
    public final mv6 H0() {
        return null;
    }

    @Override // ny2
    public final void accept(Object obj) {
        ((px8) obj).b((ow8) this.b);
    }

    @Override // ow7
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // ry6
    public final Object c(Object obj, Object obj2) {
        return chf.b((List) ((Collection) obj2), new ny6(((bx7) this.b).f, obj));
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                final qk7 qk7Var = (qk7) obj;
                if (i >= qk7Var.M && i < qk7Var.N) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final fi7 fi7Var = (fi7) qk7Var.y.get(i - qk7Var.M);
                    final long E0 = fi7.E0(fi7Var.k);
                    final boolean D = km3.D(E0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qk7Var.getResourceProvider(), qk7Var.getParentActivity());
                    if (fi7Var.I4()) {
                        arrayList.add(xo6.M0(D ? 2131747348 : 2131747373, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        y50.t(null, 2131742993, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = cn.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: jk7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            fi7 fi7Var2 = fi7Var;
                            boolean I4 = fi7Var2.I4();
                            e eVar = qk7.this;
                            boolean z = D;
                            long j = E0;
                            if (I4) {
                                eVar.presentFragment(z ? ProfileActivity.m3(j) : yx1.na(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", fi7Var2.i1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new yx1(bundle));
                            }
                        }
                    };
                    ef efVar = alertDialog$Builder.a;
                    efVar.T = charSequenceArr;
                    efVar.U = iArr;
                    efVar.Q = onClickListener;
                    qk7Var.showDialog(efVar);
                    break;
                }
                break;
            default:
                a68 a68Var = (a68) obj;
                if (view instanceof z58) {
                    z58 z58Var = (z58) view;
                    a68Var.j0(z58Var.e);
                    z58Var.performHapticFeedback(0);
                    break;
                }
                break;
        }
        return false;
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

    @Override // ay6
    public final TLRPC.Document e(TLRPC.Document document) {
        hy6 hy6Var = (hy6) this.b;
        hy6Var.b();
        TL_map.mapIndex j = hy6Var.j();
        TLRPC.Document[] documentArr = {j.index, j.style, j.glyphs};
        for (int i = 0; i < 3; i++) {
            TLRPC.Document document2 = documentArr[i];
            if (document2.id == document.id) {
                return document2;
            }
        }
        wo6.o("MAP_DOCUMENT_GONE");
        return null;
    }

    @Override // hb7
    public final void f(ga7 ga7Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                Bundle bundle = Bundle.EMPTY;
                ga7Var.a(i, (dsa) obj);
                break;
            default:
                ga7Var.f(i, (ax8) obj);
                break;
        }
    }

    @Override // wc7
    public final void g(px8 px8Var, ha7 ha7Var) {
        ((ny2) this.b).accept(px8Var);
    }

    @Override // ts4
    public final void i(float f) {
        c17 c17Var = (c17) this.b;
        k1d k1dVar = c17Var.i1.b;
        if (k1dVar.f != f) {
            k1dVar.f = f;
            k1dVar.c(false);
        }
        c17Var.G0(c17Var.g0);
    }

    @Override // vda
    public final boolean i1(int i) {
        return true;
    }

    @Override // zrb
    public final Bitmap j(BitmapFactory.Options options) {
        a27 a27Var = (a27) this.b;
        String str = a27Var.i;
        if (str == null) {
            str = a27Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // vda
    public final void l(int i) {
        s58 s58Var = (s58) this.b;
        if (s58Var.f == null && !s58Var.h.e()) {
            s58Var.n.c.c();
        }
        s58Var.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 19:
                oub oubVar = (oub) obj3;
                htc htcVar = (htc) obj;
                int i2 = htcVar.d;
                bsb bsbVar = (bsb) htcVar.H;
                oubVar.d(false, true);
                svb svbVar = oubVar.S;
                if (bsbVar != svbVar.O1 && !svbVar.b2) {
                    svbVar.h1.setSelected(i2);
                    svbVar.b2 = true;
                    ds7 ds7Var = new ds7((Object) svbVar, i2, (byte) 27);
                    xub xubVar = svbVar.z1;
                    bsb bsbVar2 = svbVar.O1;
                    if (xubVar != null && bsbVar2 != null) {
                        if (xubVar.l0()) {
                            bsbVar2.f();
                            Utilities.g.b(new ooa(svbVar, xubVar, bsbVar2.i0, bsbVar2.j0, bsbVar2, xubVar.s0.getPainting().E, xubVar.l0(), ds7Var, (byte) 2));
                            break;
                        } else {
                            ds7Var.run();
                            break;
                        }
                    } else {
                        ds7Var.run();
                        break;
                    }
                }
                break;
            case 28:
                la8 la8Var = (la8) obj3;
                htc htcVar2 = (htc) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = htcVar2.d;
                if (i3 == -1) {
                    boolean z = !la8Var.d;
                    la8Var.d = z;
                    ((g5c) view).setChecked(z);
                    la8Var.a.j3.O(true);
                    la8Var.h0(true);
                    break;
                } else if (i3 == -2) {
                    vdc vdcVar = new vdc(null);
                    vdcVar.n = la8Var.n;
                    vdcVar.c = new je5((Object) la8Var, (Object) view, (byte) 20);
                    la8Var.presentFragment(vdcVar);
                    break;
                } else if (htcVar2.a == 5 && i3 >= 0 && i3 < la8Var.f.length) {
                    if (!xo6.a0 ? floatValue < view.getMeasuredWidth() - cn.M(76.0f) : floatValue > cn.M(76.0f)) {
                        byte b3 = 7;
                        int i4 = (htcVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < la8Var.f[i4].size(); i6++) {
                            if (((ka8) la8Var.f[i4].get(i6)).b > i5) {
                                i5 = ((ka8) la8Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (htcVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < la8Var.f[i7].size(); i9++) {
                            if (((ka8) la8Var.f[i7].get(i9)).a < i8) {
                                i8 = ((ka8) la8Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = htcVar2.m;
                        ArrayList arrayList = la8Var.f[htcVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = la8Var.f[i12];
                            if (arrayList2 != null) {
                                i11 = Math.max(1, arrayList2.size()) + i11;
                            }
                        }
                        na8 na8Var = new na8(charSequence, arrayList, max, i10, 28 - i11);
                        na8Var.f = new x28(la8Var, b3);
                        na8Var.h = new d28(la8Var, htcVar2, (byte) 15);
                        la8Var.presentFragment(na8Var);
                        break;
                    } else {
                        if (la8Var.f[htcVar2.d].isEmpty()) {
                            ((u48) view).setChecked(true);
                            la8Var.f[htcVar2.d].add(new ka8(0, 1439));
                            la8Var.g0(htcVar2.d);
                        } else {
                            la8Var.f[htcVar2.d].clear();
                            ((u48) view).setChecked(false);
                        }
                        ((u48) view).setValue(la8.k0(la8Var.f[htcVar2.d]));
                        la8Var.h0(true);
                        break;
                    }
                }
                break;
            default:
                final na8 na8Var2 = (na8) obj3;
                htc htcVar3 = (htc) obj;
                final View view2 = (View) obj2;
                int i13 = na8Var2.c;
                int i14 = na8Var2.d;
                ArrayList arrayList3 = na8Var2.b;
                int i15 = htcVar3.d;
                if (i15 == -1) {
                    na8Var2.r = !na8Var2.r;
                    arrayList3.clear();
                    if (na8Var2.r) {
                        arrayList3.add(new ka8(0, 1439));
                    }
                    g5c g5cVar = (g5c) view2;
                    boolean z2 = na8Var2.r;
                    htcVar3.e = z2;
                    g5cVar.setChecked(z2);
                    boolean z3 = na8Var2.r;
                    g5cVar.b(l8c.v0(null, z3 ? l8c.Z5 : l8c.Y5, false), z3);
                    na8Var2.n.j3.O(true);
                    x28 x28Var = na8Var2.f;
                    if (x28Var != null) {
                        x28Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || na8Var2.g0()) {
                        if (na8Var2.g0()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new ka8(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((ka8) y50.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new ka8(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    x28 x28Var2 = na8Var2.f;
                    if (x28Var2 != null) {
                        x28Var2.run();
                    }
                    na8Var2.n.j3.O(true);
                    break;
                } else if (htcVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    ka8 ka8Var = i17 >= 0 ? (ka8) arrayList3.get(i17) : null;
                    final ka8 ka8Var2 = (ka8) arrayList3.get(i);
                    int i18 = i + 1;
                    ka8 ka8Var3 = i18 < arrayList3.size() ? (ka8) arrayList3.get(i18) : null;
                    int i19 = htcVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = na8Var2.getParentActivity();
                        String M0 = xo6.M0(2131752693, null);
                        int i20 = ka8Var2.a;
                        if (ka8Var != null) {
                            i13 = ka8Var.b + 1;
                        }
                        int i21 = ka8Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        el.U(parentActivity, M0, i20, i13, i21, new kyc() { // from class: ma8
                            @Override // kyc
                            public final void a(Object obj4) {
                                byte b4 = objArr2;
                                ka8 ka8Var4 = ka8Var2;
                                View view3 = view2;
                                na8 na8Var3 = na8Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean h0 = na8Var3.h0();
                                        int intValue = num.intValue();
                                        ka8Var4.a = intValue;
                                        ((c5c) view3).w(ka8.a(intValue), true);
                                        if (h0 != na8Var3.h0()) {
                                            na8Var3.n.j3.O(true);
                                        }
                                        x28 x28Var3 = na8Var3.f;
                                        if (x28Var3 != null) {
                                            x28Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean h02 = na8Var3.h0();
                                        int intValue2 = num.intValue();
                                        ka8Var4.b = intValue2;
                                        ((c5c) view3).w(ka8.a(intValue2), true);
                                        if (h02 != na8Var3.h0()) {
                                            na8Var3.n.j3.O(true);
                                        }
                                        x28 x28Var4 = na8Var3.f;
                                        if (x28Var4 != null) {
                                            x28Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = na8Var2.getParentActivity();
                        String M02 = xo6.M0(2131752699, null);
                        int i22 = ka8Var2.b;
                        int i23 = ka8Var2.a + 1;
                        if (ka8Var3 != null) {
                            i14 = ka8Var3.a - 1;
                        }
                        el.U(parentActivity2, M02, i22, i23, i14, new kyc() { // from class: ma8
                            @Override // kyc
                            public final void a(Object obj4) {
                                byte b4 = b2;
                                ka8 ka8Var4 = ka8Var2;
                                View view3 = view2;
                                na8 na8Var3 = na8Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean h0 = na8Var3.h0();
                                        int intValue = num.intValue();
                                        ka8Var4.a = intValue;
                                        ((c5c) view3).w(ka8.a(intValue), true);
                                        if (h0 != na8Var3.h0()) {
                                            na8Var3.n.j3.O(true);
                                        }
                                        x28 x28Var3 = na8Var3.f;
                                        if (x28Var3 != null) {
                                            x28Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean h02 = na8Var3.h0();
                                        int intValue2 = num.intValue();
                                        ka8Var4.b = intValue2;
                                        ((c5c) view3).w(ka8.a(intValue2), true);
                                        if (h02 != na8Var3.h0()) {
                                            na8Var3.n.j3.O(true);
                                        }
                                        x28 x28Var4 = na8Var3.f;
                                        if (x28Var4 != null) {
                                            x28Var4.run();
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
                            arrayList3.add(new ka8(0, 1439));
                        }
                        na8Var2.n.j3.O(true);
                        x28 x28Var3 = na8Var2.f;
                        if (x28Var3 != null) {
                            x28Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // zc7
    public final Object n(ib7 ib7Var, ha7 ha7Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                wc7 wc7Var = (wc7) obj;
                if (ib7Var.i()) {
                    return q06.b;
                }
                ib7Var.t();
                wc7Var.g(ib7Var.t, ha7Var);
                cd7.W(ib7Var, ha7Var, i, new cta(0));
                return q06.b;
            default:
                return ib7Var.o(ha7Var, b16.u((s67) obj), -1, -9223372036854775807L);
        }
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            musicPlayerService.a(fi7Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // vda
    public final mv6 u0() {
        return null;
    }

    @Override // hg4
    public final void v0(float f, int i) {
        byte b = this.a;
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                uw6 uw6Var = (uw6) obj;
                uw6Var.setScaleX(cn.V1(1.0f, 1.019f, f));
                uw6Var.setScaleY(cn.V1(1.0f, 1.019f, f));
                break;
            default:
                ((f07) obj).j0();
                break;
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        int i2;
        k4a k4aVar;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ys6 ys6Var = (ys6) obj;
                ys6Var.H.f2(ys6Var.s, ys6Var.w, ys6Var.x);
                break;
            case 1:
                rt6 rt6Var = (rt6) obj;
                ev6 ev6Var = rt6Var.K;
                ev6Var.R1(0, true);
                TLMethod_account_deleteAccount_layer142 tLMethod_account_deleteAccount_layer142 = new TLMethod_account_deleteAccount_layer142();
                tLMethod_account_deleteAccount_layer142.reason = "Forgot password";
                i2 = ((e) ev6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_deleteAccount_layer142, new uk5(rt6Var, (byte) 5), 10);
                break;
            case 24:
                ((u58) obj).run();
                break;
            default:
                a68 a68Var = ((x58) obj).b;
                SparseArray sparseArray = a68Var.M;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    y58 y58Var = (y58) sparseArray.valueAt(i3);
                    TLRPC.Document document = y58Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        j4a j4aVar = a68Var.getMediaDataController().D0;
                        TLRPC.Document document2 = y58Var.e;
                        ArrayList arrayList2 = j4aVar.e;
                        if (document2 != null) {
                            if (!j4aVar.f) {
                                j4aVar.f(true);
                                j4aVar.f = true;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList2.size()) {
                                    if (((i4a) arrayList2.get(i4)).a == null || ((i4a) arrayList2.get(i4)).a.id != document2.id) {
                                        i4++;
                                    } else {
                                        arrayList2.remove(i4);
                                    }
                                }
                            }
                        }
                    }
                    if (y58Var.g != null && (k4aVar = (k4a) a68Var.getMediaDataController().d0.get(y58Var.g)) != null) {
                        k4aVar.c = true;
                        k4aVar.a();
                        int i5 = k4aVar.a;
                        ok4 I = ok4.I(i5);
                        String str = k4aVar.b;
                        I.b(str, false);
                        x57.e0(i5).l1(str, null, true);
                    }
                    if (y58Var == a68Var.K) {
                        a68Var.Q = null;
                        a68Var.K = (y58) a68Var.b.get(0);
                        a68Var.L = true;
                    }
                    a68Var.a.remove(y58Var);
                    a68Var.c.remove(y58Var);
                }
                a68Var.getMediaDataController().D0.h();
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i6);
                    TLMethod_account_saveRingtone tLMethod_account_saveRingtone = new TLMethod_account_saveRingtone();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tLMethod_account_saveRingtone.id = tL_inputDocument;
                    tL_inputDocument.id = document3.id;
                    tL_inputDocument.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    tLMethod_account_saveRingtone.unsave = true;
                    a68Var.getConnectionsManager().sendRequest(tLMethod_account_saveRingtone, new lj2(b2));
                }
                a68Var.k0();
                a68Var.p0();
                a68Var.e.f();
                efVar.dismiss();
                break;
        }
    }

    public /* synthetic */ xs6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vda
    public final void l1(ArrayList arrayList) {
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    private final void a(float f, int i) {
    }

    private final void h(float f, int i) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }
}
