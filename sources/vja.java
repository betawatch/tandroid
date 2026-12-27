// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class vja implements en9, uob, wk2, ks7, rz5, ve, h1f, yfe, r65, p23, zf4, cge, qi8, ei0, OnSuccessListener, avb, w7b, CameraController.VideoTakeCallback, v68, ey2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vja(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        gvb gvbVar = (gvb) this.b;
        r26 J0 = an.J0(h8fVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gvbVar.w.getLayoutParams();
        marginLayoutParams.topMargin = gvbVar.c ? 0 : h8fVar.d();
        marginLayoutParams.bottomMargin = gvbVar.c ? h8fVar.a.f(2).d : h8fVar.a();
        marginLayoutParams.leftMargin = J0.a;
        marginLayoutParams.rightMargin = J0.c;
        uub uubVar = gvbVar.s;
        if (uubVar != null) {
            uubVar.requestLayout();
        }
        vub vubVar = gvbVar.w;
        if (vubVar != null) {
            vubVar.requestLayout();
        }
        return h8f.b;
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        View view = ((jdb) this.b).b;
        if (view instanceof yn1) {
            ((yn1) view).V();
        } else {
            view.invalidate();
        }
    }

    @Override // ks7
    public final void a(String str) {
        nob storiesController;
        t0b t0bVar = ((xxa) this.b).d;
        storiesController = t0bVar.getStoriesController();
        storiesController.q(t0bVar.c1, str, new rxa(t0bVar, (byte) 1));
    }

    @Override // ey2
    public final void accept(Object obj) {
        ((p06) this.b).c((h93) obj);
    }

    @Override // r65
    public final void b(Canvas canvas) {
        a7b a7bVar = (a7b) this.b;
        canvas.save();
        canvas.translate(a7bVar.a.getX(), a7bVar.a.getY());
        a7bVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // qi8
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                xfe xfeVar = (xfe) obj;
                if (i != 1) {
                    if (i != 3) {
                        xfeVar.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    xfeVar.a(Boolean.TRUE, null);
                    break;
                }
                break;
            case 14:
                a55 a55Var = (a55) obj;
                if (i != 1) {
                    if (i != 3) {
                        a55Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    a55Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
            default:
                ui2 ui2Var = (ui2) obj;
                if (i != 1) {
                    if (i != 3) {
                        ui2Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    ui2Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
        }
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        yja yjaVar = (yja) this.b;
        LinkedHashMap linkedHashMap = yjaVar.f2;
        xja xjaVar = yjaVar.S1;
        HashSet hashSet = yjaVar.Y1;
        if (view instanceof ymd) {
            linkedHashMap.clear();
            yjaVar.Z0(true);
        } else if (view instanceof jka) {
            jka jkaVar = (jka) view;
            TLRPC.User user = jkaVar.getUser();
            TLRPC.Chat chat = jkaVar.getChat();
            long j = user != null ? user.id : -chat.id;
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                Long valueOf = Long.valueOf(j);
                if (user == null) {
                    user = chat;
                }
                linkedHashMap.put(valueOf, user);
            }
            if (hashSet.size() != 11 || yjaVar.l2 != 1) {
                byte b = 2;
                if (hashSet.size() != jq0.g() + 1 || yjaVar.l2 != 2) {
                    xjaVar.b(true, hashSet, new sja(yjaVar, (byte) 1), null);
                    yjaVar.e1(true, false);
                    if (chat != null && !xg2.t0(chat) && hashSet.contains(Long.valueOf(j))) {
                        Context context = yjaVar.q1.getContext();
                        bqd bqdVar = yjaVar.K0;
                        f6a f6aVar = new f6a(yjaVar, j, b);
                        sja sjaVar = new sja(yjaVar, (byte) 2);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
                        boolean V = xg2.V(chat);
                        String M0 = oo6.M0(V ? 2131753352 : 2131753350, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = oo6.M0(V ? 2131753351 : 2131753349, null);
                        alertDialog$Builder.j(oo6.M0(2131754479, "Add"), new n(atomicBoolean, sjaVar, (byte) 19));
                        alertDialog$Builder.g(oo6.M0(2131752532, "Cancel"), new pfa((byte) 8));
                        alertDialog$Builder.i(new bh(atomicBoolean, f6aVar, (byte) 4));
                        alertDialog$Builder.o();
                    } else if (chat != null) {
                        yjaVar.U0();
                    }
                }
            }
            hashSet.remove(Long.valueOf(j));
            yjaVar.b1();
            return;
        }
        if (view instanceof aka) {
            long hashCode = ((aka) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == jq0.i() + 1 && yjaVar.l2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                yjaVar.b1();
                return;
            }
            xjaVar.b(true, hashSet, new sja(yjaVar, (byte) 3), yjaVar.e2);
            if (TextUtils.isEmpty(yjaVar.h2)) {
                yjaVar.e1(true, false);
                return;
            }
            yjaVar.h2 = null;
            xjaVar.setText("");
            yjaVar.e1(false, false);
            yjaVar.e1(true, true);
        }
    }

    @Override // h1f
    public final void e(int i, int i2) {
        c5b c5bVar = (c5b) this.b;
        c5bVar.x = i;
        c5bVar.y = i2;
        z4b z4bVar = c5bVar.P;
        if (z4bVar != null) {
            z4bVar.invalidate();
        }
    }

    @Override // wk2
    public final void f() {
        ewa ewaVar = (ewa) this.b;
        float progress = 1.0f - (ewaVar.d.getProgress() * 0.143f);
        vg0 vg0Var = ewaVar.a;
        vg0Var.setScaleX(progress);
        vg0Var.setScaleY(progress);
        ewaVar.invalidate();
    }

    @Override // uob
    public final void g(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                dla dlaVar = (dla) obj;
                if (dlaVar != null) {
                    dlaVar.c();
                    break;
                }
                break;
            default:
                gob gobVar = (gob) obj;
                if (z) {
                    gobVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // yfe
    public final Object h(Integer num, Object obj) {
        return (CharSequence) ((vb) this.b).a((Integer) obj);
    }

    @Override // w7b
    public final void i(s7b s7bVar, float f, float f2) {
        ppb ppbVar = (ppb) this.b;
        if (ppbVar.v.y) {
            return;
        }
        s7bVar.q = new opb(ppbVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = ppbVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s7b) obj).j(f, f2, sqrt, false);
        }
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e T;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 12:
                ((tfb) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            case 16:
                uhb uhbVar = (uhb) obj3;
                zae zaeVar = (zae) obj;
                Object obj4 = zaeVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (T = LaunchActivity.T()) != null) {
                        T.presentFragment(new bwe());
                        break;
                    }
                } else {
                    xhb.t1(uhbVar.getContext(), false, 0L, uhbVar.c, (TL_stars.StarsTransaction) zaeVar.H, uhbVar.b);
                    break;
                }
                break;
            default:
                ((wxb) obj3).i0((zae) obj);
                break;
        }
    }

    @Override // avb
    public final void k(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + an.M(7.0f)) - (an.M(14.0f) * pow), (rectF.bottom + an.M(7.0f)) - (an.M(14.0f) * pow), an.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override // p23
    public final void l(long j) {
        ((vcb) this.b).g();
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                ((x2b) obj).getMessagesController().Q3(1);
                break;
            case 21:
                enb enbVar = (enb) obj;
                enbVar.e.presentFragment(new StickersActivity(enbVar.d ? 1 : 0, null));
                dfVar.dismiss();
                break;
            default:
                an.x1((fnb) obj);
                dfVar.dismiss();
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        mtb mtbVar = (mtb) this.b;
        nub nubVar = mtbVar.a;
        im9 im9Var = nubVar.S0;
        int i = nubVar.c;
        if (im9Var != null) {
            im9Var.g(true);
        }
        if (nubVar.q0()) {
            nubVar.s.d();
        }
        if (nubVar.K1 == null || nubVar.F0 == null) {
            return;
        }
        nubVar.U1 = false;
        nubVar.V1 = false;
        ef1 ef1Var = nubVar.G0;
        if (ef1Var != null) {
            ef1Var.g(false);
        }
        if (j <= 800) {
            nubVar.f(false, true);
            nubVar.d0(false);
            nubVar.N0.b(false, true);
            im9 im9Var2 = nubVar.S0;
            if (im9Var2 != null) {
                im9Var2.g(true);
            }
            try {
                nubVar.K1.delete();
                nubVar.K1 = null;
            } catch (Exception e) {
                lk4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            }
            return;
        }
        nubVar.i0(false, true);
        vqb o = vqb.o(nubVar.K1, str, j);
        o.J0 = nubVar.z0;
        o.K0 = nubVar.A0;
        o.A();
        nubVar.f(false, true);
        nubVar.d0(false);
        nubVar.N0.b(false, true);
        im9 im9Var3 = nubVar.S0;
        if (im9Var3 != null) {
            im9Var3.g(true);
        }
        if (!nubVar.E0.i()) {
            nubVar.O1 = o;
            ssb.a(i, o);
            nubVar.P1 = false;
            int videoWidth = nubVar.F0.getVideoWidth();
            int videoHeight = nubVar.F0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                vqb vqbVar = nubVar.O1;
                vqbVar.k0 = videoWidth;
                vqbVar.l0 = videoHeight;
                vqbVar.z();
            }
            nubVar.K(new ktb(mtbVar, (byte) 3), 0L);
            return;
        }
        nubVar.K1 = null;
        o.P = 1.0f;
        if (nubVar.E0.l(o)) {
            vqb a = vqb.a(nubVar.E0.getLayout(), nubVar.E0.getContent());
            nubVar.O1 = a;
            ssb.a(i, a);
            nubVar.P1 = false;
            int videoWidth2 = nubVar.F0.getVideoWidth();
            int videoHeight2 = nubVar.F0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                vqb vqbVar2 = nubVar.O1;
                vqbVar2.k0 = videoWidth2;
                vqbVar2.l0 = videoHeight2;
                vqbVar2.z();
            }
        }
        nubVar.m0(true);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                e91 e91Var = (e91) obj2;
                xwb xwbVar = (xwb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < xwbVar.a.size(); i++) {
                    wwb wwbVar = (wwb) xwbVar.a.get(i);
                    ulb ulbVar = new ulb();
                    ulbVar.a = wwbVar.a;
                    ulbVar.b = wwbVar.d;
                    ulbVar.c = wwbVar.e;
                    ulbVar.d = wwbVar.b;
                    ulbVar.e = wwbVar.c;
                    arrayList.add(ulbVar);
                }
                e91Var.a(arrayList);
                break;
            default:
                vlb vlbVar = (vlb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    lk4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((ly5) list.get(0)).c;
                    String[] strArr = k1h.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        k1h.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    vlbVar.g0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((ly5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(vlbVar.g0);
                    sb.append(" ");
                    dd9.r(((ly5) list.get(0)).a, sb);
                    o24.g(vlbVar.g0);
                    break;
                }
                break;
        }
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        hh7 hh7Var;
        qi9 x;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                w0b w0bVar = (w0b) obj;
                ImageReceiver imageReceiver2 = w0bVar.d;
                ImageReceiver imageReceiver3 = w0bVar.c;
                if (z && !z2 && (hh7Var = w0bVar.n) != null && hh7Var.C2() && imageReceiver3.m() != null) {
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.m().recycle();
                    }
                    imageReceiver2.e0(Utilities.D(imageReceiver3.m(), false));
                }
                if (z && !z2 && w0bVar.A0 && imageReceiver3.m() != null) {
                    int K0 = an.K0(imageReceiver3.m());
                    w0bVar.a = K0;
                    CheckBoxBase checkBoxBase = w0bVar.V;
                    if (checkBoxBase != null && checkBoxBase.x != (s = fqd.s(K0, fqd.q1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                gmb gmbVar = (gmb) obj;
                if (z && !z2 && (x = imageReceiver.x()) != null) {
                    gmbVar.q(x);
                    break;
                }
                break;
        }
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    private final void r(ImageReceiver imageReceiver) {
    }

    private final void m(int i, Drawable drawable) {
    }

    private final void n(int i, Drawable drawable) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
