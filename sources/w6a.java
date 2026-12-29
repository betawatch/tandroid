// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class w6a implements um3, t18, rk9, sg9, rg9, egb, li2, an7, fu5, re, cxf, obf, s25, xz2, lc4, sbf, gd8, lh0, OnSuccessListener, fmb, oza, CameraController.VideoTakeCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w6a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        dc7 dc7Var;
        ic9 x;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                qsa qsaVar = (qsa) obj;
                ImageReceiver imageReceiver2 = qsaVar.d;
                ImageReceiver imageReceiver3 = qsaVar.c;
                if (z && !z2 && (dc7Var = qsaVar.n) != null && dc7Var.E2() && imageReceiver3.m() != null) {
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.m().recycle();
                    }
                    imageReceiver2.d0(Utilities.E(imageReceiver3.m(), false));
                }
                if (z && !z2 && qsaVar.A0 && imageReceiver3.m() != null) {
                    int K0 = nm.K0(imageReceiver3.m());
                    qsaVar.a = K0;
                    CheckBoxBase checkBoxBase = qsaVar.V;
                    if (checkBoxBase != null && checkBoxBase.x != (s = yle.s(K0, yle.q1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                qdb qdbVar = (qdb) obj;
                if (z && !z2 && (x = imageReceiver.x()) != null) {
                    qdbVar.q(x);
                    break;
                }
                break;
        }
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        View view = ((x4b) this.b).b;
        if (view instanceof pm1) {
            ((pm1) view).Y();
        } else {
            view.invalidate();
        }
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // um3
    public final boolean K() {
        return false;
    }

    @Override // an7
    public final void a(String str) {
        xfb storiesController;
        nsa nsaVar = (nsa) ((zzf) this.b).e;
        storiesController = nsaVar.getStoriesController();
        storiesController.q(nsaVar.c1, str, new aqa(nsaVar, (byte) 1));
    }

    @Override // s25
    public final void b(Canvas canvas) {
        sya syaVar = (sya) this.b;
        canvas.save();
        canvas.translate(syaVar.a.getX(), syaVar.a.getY());
        syaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // egb
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                vda vdaVar = (vda) obj;
                if (vdaVar != null) {
                    vdaVar.c();
                    break;
                }
                break;
            default:
                pfb pfbVar = (pfb) obj;
                if (z) {
                    pfbVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // gd8
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                b15 b15Var = (b15) obj;
                if (i != 1) {
                    if (i != 3) {
                        b15Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    b15Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
            default:
                kg2 kg2Var = (kg2) obj;
                if (i != 1) {
                    if (i != 3) {
                        kg2Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    kg2Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x011f  */
    @Override // rg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float f, float f2, int i, View view) {
        long j;
        qca qcaVar = (qca) this.b;
        LinkedHashMap linkedHashMap = qcaVar.f2;
        pca pcaVar = qcaVar.S1;
        HashSet hashSet = qcaVar.Y1;
        byte b = 3;
        if (view instanceof pie) {
            linkedHashMap.clear();
            qcaVar.Z0(true);
        } else if (view instanceof bda) {
            bda bdaVar = (bda) view;
            k2d user = bdaVar.getUser();
            bxb chat = bdaVar.getChat();
            long j2 = user != null ? user.id : -chat.id;
            if (hashSet.contains(Long.valueOf(j2))) {
                hashSet.remove(Long.valueOf(j2));
            } else {
                hashSet.add(Long.valueOf(j2));
                Long valueOf = Long.valueOf(j2);
                if (user == null) {
                    user = chat;
                }
                linkedHashMap.put(valueOf, user);
            }
            if (hashSet.size() != 11 || qcaVar.l2 != 1) {
                j = 1;
                if (hashSet.size() != mp0.g() + 1 || qcaVar.l2 != 2) {
                    pcaVar.b(true, hashSet, new kca(qcaVar, (byte) 1), null);
                    qcaVar.e1(true, false);
                    if (chat != null && !qe2.t0(chat) && hashSet.contains(Long.valueOf(j2))) {
                        Context context = qcaVar.q1.getContext();
                        ule uleVar = qcaVar.K0;
                        xy9 xy9Var = new xy9(qcaVar, j2, b);
                        kca kcaVar = new kca(qcaVar, (byte) 2);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                        boolean V = qe2.V(chat);
                        String M0 = fj6.M0(V ? 2131753352 : 2131753350, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(V ? 2131753351 : 2131753349, null);
                        alertDialog$Builder.j(fj6.M0(2131754479, "Add"), new n(atomicBoolean, kcaVar, (byte) 19));
                        alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), new xha((byte) 7));
                        alertDialog$Builder.i(new yg(atomicBoolean, xy9Var, (byte) 4));
                        alertDialog$Builder.o();
                    } else if (chat != null) {
                        qcaVar.U0();
                    }
                    if (view instanceof sca) {
                        return;
                    }
                    long hashCode = ((sca) view).getCountry().default_name.hashCode();
                    if (hashSet.contains(Long.valueOf(hashCode))) {
                        hashSet.remove(Long.valueOf(hashCode));
                    } else {
                        hashSet.add(Long.valueOf(hashCode));
                    }
                    if (hashSet.size() == mp0.i() + j && qcaVar.l2 == 3) {
                        hashSet.remove(Long.valueOf(hashCode));
                        qcaVar.b1();
                        return;
                    }
                    pcaVar.b(true, hashSet, new kca(qcaVar, (byte) 3), qcaVar.e2);
                    if (TextUtils.isEmpty(qcaVar.h2)) {
                        qcaVar.e1(true, false);
                        return;
                    }
                    qcaVar.h2 = null;
                    pcaVar.setText("");
                    qcaVar.e1(false, false);
                    qcaVar.e1(true, true);
                    return;
                }
            }
            hashSet.remove(Long.valueOf(j2));
            qcaVar.b1();
            return;
        }
        j = 1;
        if (view instanceof sca) {
        }
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        return ((gca) this.b).V0(i, view);
    }

    @Override // li2
    public final void g() {
        qoa qoaVar = (qoa) this.b;
        float progress = 1.0f - (qoaVar.d.getProgress() * 0.143f);
        cg0 cg0Var = qoaVar.a;
        cg0Var.setScaleX(progress);
        cg0Var.setScaleY(progress);
        qoaVar.invalidate();
    }

    @Override // obf
    public final Object h(Integer num, Object obj) {
        return (CharSequence) ((tb) this.b).a((Integer) obj);
    }

    @Override // oza
    public final void i(kza kzaVar, float f, float f2) {
        xgb xgbVar = (xgb) this.b;
        if (xgbVar.v.y) {
            return;
        }
        kzaVar.q = new wgb(xgbVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = xgbVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((kza) obj).j(f, f2, sqrt, false);
        }
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e T;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 16:
                ((h7b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            default:
                i9b i9bVar = (i9b) obj3;
                v6f v6fVar = (v6f) obj;
                Object obj4 = v6fVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (T = LaunchActivity.T()) != null) {
                        T.presentFragment(new wrf());
                        break;
                    }
                } else {
                    l9b.t1(i9bVar.getContext(), false, 0L, i9bVar.c, (TL_stars.StarsTransaction) v6fVar.H, i9bVar.b);
                    break;
                }
                break;
        }
    }

    @Override // cxf
    public final void k(int i, int i2) {
        uwa uwaVar = (uwa) this.b;
        uwaVar.x = i;
        uwaVar.y = i2;
        rwa rwaVar = uwaVar.P;
        if (rwaVar != null) {
            rwaVar.invalidate();
        }
    }

    @Override // fmb
    public final void l(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + nm.M(7.0f)) - (nm.M(14.0f) * pow), (rectF.bottom + nm.M(7.0f)) - (nm.M(14.0f) * pow), nm.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override // xz2
    public final void m(long j) {
        ((j4b) this.b).g();
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        skb skbVar = (skb) this.b;
        rlb rlbVar = skbVar.a;
        vf9 vf9Var = rlbVar.S0;
        int i = rlbVar.c;
        if (vf9Var != null) {
            vf9Var.g(true);
        }
        if (rlbVar.q0()) {
            rlbVar.s.d();
        }
        if (rlbVar.K1 == null || rlbVar.F0 == null) {
            return;
        }
        rlbVar.U1 = false;
        rlbVar.V1 = false;
        w89 w89Var = rlbVar.G0;
        if (w89Var != null) {
            w89Var.f(false);
        }
        if (j <= 800) {
            rlbVar.f(false, true);
            rlbVar.d0(false);
            rlbVar.N0.b(false, true);
            vf9 vf9Var2 = rlbVar.S0;
            if (vf9Var2 != null) {
                vf9Var2.g(true);
            }
            try {
                rlbVar.K1.delete();
                rlbVar.K1 = null;
            } catch (Exception e) {
                ug4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            }
            return;
        }
        rlbVar.i0(false, true);
        fib o = fib.o(rlbVar.K1, str, j);
        o.J0 = rlbVar.z0;
        o.K0 = rlbVar.A0;
        o.A();
        rlbVar.f(false, true);
        rlbVar.d0(false);
        rlbVar.N0.b(false, true);
        vf9 vf9Var3 = rlbVar.S0;
        if (vf9Var3 != null) {
            vf9Var3.g(true);
        }
        if (!rlbVar.E0.i()) {
            rlbVar.O1 = o;
            gb1.a(i, o);
            rlbVar.P1 = false;
            int videoWidth = rlbVar.F0.getVideoWidth();
            int videoHeight = rlbVar.F0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                fib fibVar = rlbVar.O1;
                fibVar.k0 = videoWidth;
                fibVar.l0 = videoHeight;
                fibVar.z();
            }
            rlbVar.K(new qkb(skbVar, (byte) 3), 0L);
            return;
        }
        rlbVar.K1 = null;
        o.P = 1.0f;
        if (rlbVar.E0.l(o)) {
            fib a = fib.a(rlbVar.E0.getLayout(), rlbVar.E0.getContent());
            rlbVar.O1 = a;
            gb1.a(i, a);
            rlbVar.P1 = false;
            int videoWidth2 = rlbVar.F0.getVideoWidth();
            int videoHeight2 = rlbVar.F0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                fib fibVar2 = rlbVar.O1;
                fibVar2.k0 = videoWidth2;
                fibVar2.l0 = videoHeight2;
                fibVar2.z();
            }
        }
        rlbVar.m0(true);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                b81 b81Var = (b81) obj2;
                pob pobVar = (pob) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < pobVar.a.size(); i++) {
                    oob oobVar = (oob) pobVar.a.get(i);
                    edb edbVar = new edb();
                    edbVar.a = oobVar.a;
                    edbVar.b = oobVar.d;
                    edbVar.c = oobVar.e;
                    edbVar.d = oobVar.b;
                    edbVar.e = oobVar.c;
                    arrayList.add(edbVar);
                }
                b81Var.a(arrayList);
                break;
            default:
                fdb fdbVar = (fdb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    ug4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((at5) list.get(0)).c;
                    String[] strArr = ixh.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        ixh.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    fdbVar.g0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((at5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(fdbVar.g0);
                    sb.append(" ");
                    y69.r(((at5) list.get(0)).a, sb);
                    oz3.g(fdbVar.g0);
                    break;
                }
                break;
        }
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // rk9
    public final void s(long j, r88 r88Var) {
        cyg.a(j, r88Var, ((r9a) this.b).c);
    }

    @Override // um3
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        im3 im3Var = (im3) this.b;
        int i3 = im3Var.N0;
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = im3Var.F0;
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList2.add((dc7) hashMap.get((ol4) it.next()));
        }
        hashMap.clear();
        im3Var.R(false);
        boolean z3 = true;
        if (arrayList.size() > 1 || ((bn7) arrayList.get(0)).a == t9f.h(j5.a(i3).a).e() || charSequence != null) {
            int i4 = 0;
            while (i4 < arrayList.size()) {
                long j = ((bn7) arrayList.get(i4)).a;
                if (charSequence != null) {
                    oha.B(j5.a(i3).a).q0(mha.c(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                }
                oha.B(j5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                i4++;
                z3 = z3;
            }
            boolean z4 = z3;
            an3Var.finishFragment();
            return z4;
        }
        long j2 = ((bn7) arrayList.get(0)).a;
        Bundle m = eu2.m("scrollToTopOnResume", true);
        if (gj3.B(j2)) {
            m.putInt("enc_id", (int) (j2 & 4294967295L));
        } else {
            if (gj3.D(j2)) {
                m.putLong("user_id", j2);
            } else {
                m.putLong("chat_id", -j2);
            }
            if (!mk7.w1(j5.a(i3).a).C(m, an3Var, null, null)) {
                return true;
            }
        }
        yv1 yv1Var = new yv1(m);
        an3Var.presentFragment(yv1Var, true);
        yv1Var.tc(arrayList2);
        return true;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ((rua) obj).getMessagesController().O3(1);
                break;
            case 24:
                neb nebVar = (neb) obj;
                nebVar.e.presentFragment(new StickersActivity(nebVar.d ? 1 : 0, null));
                zeVar.dismiss();
                break;
            default:
                nm.x1((oeb) obj);
                zeVar.dismiss();
                break;
        }
    }

    @Override // um3
    public final boolean w(an3 an3Var) {
        return false;
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        p8a p8aVar = (p8a) this.b;
        ex5 J0 = nm.J0(b4gVar, false);
        p8aVar.setPadding(J0.a, J0.b, J0.c, J0.d);
        return b4g.b;
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    private final void q(ImageReceiver imageReceiver) {
    }

    private final void v(ImageReceiver imageReceiver) {
    }

    private final void n(int i, Drawable drawable) {
    }

    private final void o(int i, Drawable drawable) {
    }

    @Override // lc4
    public final void V(float f, int i) {
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }
}
