// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class xoa implements ir5, d2d, kic, hz4, xz2, ta4, oic, a88, kg0, OnSuccessListener, md, bib, jva, CameraController.VideoTakeCallback, lw7, kv2, Vector.TLDeserializer, lqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xoa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        View view = ((s0b) this.b).b;
        if (view instanceof em1) {
            ((em1) view).W();
        } else {
            view.invalidate();
        }
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        t87 t87Var;
        l79 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yoa yoaVar = (yoa) obj;
                ImageReceiver imageReceiver2 = yoaVar.d;
                ImageReceiver imageReceiver3 = yoaVar.c;
                if (z && !z2 && (t87Var = yoaVar.n) != null && t87Var.t2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && yoaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = ol.J0(imageReceiver3.n());
                    yoaVar.a = J0;
                    CheckBoxBase checkBoxBase = yoaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = xtb.v(J0, xtb.p1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                q9b q9bVar = (q9b) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    q9bVar.q(y);
                    break;
                }
                break;
        }
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // hz4
    public final void a(Canvas canvas) {
        oua ouaVar = (oua) this.b;
        canvas.save();
        canvas.translate(ouaVar.a.getX(), ouaVar.a.getY());
        ouaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // kv2
    public final void accept(Object obj) {
        ((gs5) this.b).c((o63) obj);
    }

    @Override // lqa
    public final float b(RecyclerView recyclerView) {
        return nqa.j(recyclerView);
    }

    @Override // a88
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                jic jicVar = (jic) obj;
                if (i != 1) {
                    if (i != 3) {
                        jicVar.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    jicVar.a(Boolean.TRUE, null);
                    break;
                }
                break;
            case 8:
                ry4 ry4Var = (ry4) obj;
                if (i != 1) {
                    if (i != 3) {
                        ry4Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    ry4Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
            default:
                gg2 gg2Var = (gg2) obj;
                if (i != 1) {
                    if (i != 3) {
                        gg2Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    gg2Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
        }
    }

    @Override // jva
    public final void d(fva fvaVar, float f, float f2) {
        zcb zcbVar = (zcb) this.b;
        if (zcbVar.v.y) {
            return;
        }
        fvaVar.q = new ycb(zcbVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = zcbVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fva) obj).k(f, f2, sqrt, false);
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 24:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override // d2d
    public final void e(int i, int i2) {
        psa psaVar = (psa) this.b;
        psaVar.x = i;
        psaVar.y = i2;
        jsa jsaVar = psaVar.M;
        if (jsaVar != null) {
            jsaVar.invalidate();
        }
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                ((c3b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            case 10:
                c5b c5bVar = (c5b) obj3;
                cec cecVar = (cec) obj;
                Object obj4 = cecVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                        S.presentFragment(new ywc());
                        break;
                    }
                } else {
                    f5b.l1(c5bVar.getContext(), false, 0L, c5bVar.c, (TL_stars.StarsTransaction) cecVar.H, c5bVar.b);
                    break;
                }
                break;
            case 23:
                ((xkb) obj3).a0((cec) obj);
                break;
            default:
                ((tyb) obj3).a0((cec) obj, (View) obj2);
                break;
        }
    }

    @Override // kic
    public final Object g(Integer num, Object obj) {
        return (CharSequence) ((sb) this.b).a((Integer) obj);
    }

    @Override // bib
    public final void h(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + ol.M(7.0f)) - (ol.M(14.0f) * pow), (rectF.bottom + ol.M(7.0f)) - (ol.M(14.0f) * pow), ol.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override // lqa
    public final RecyclerView i(View view) {
        ((e5b) this.b).getClass();
        return ((c5b) view).a;
    }

    @Override // xz2
    public final void k(long j) {
        ((e0b) this.b).f();
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                pab pabVar = (pab) obj;
                pabVar.e.presentFragment(new StickersActivity(pabVar.d ? 1 : 0, null));
                pdVar.dismiss();
                break;
            case 16:
                ol.u1((qab) obj);
                pdVar.dismiss();
                break;
            case 27:
                ThemeActivity themeActivity = ((hub) obj).a;
                boolean D0 = themeActivity.D0(ol.P1() ? 18 : 16);
                if (themeActivity.C0(17, true)) {
                    D0 = true;
                }
                if (D0) {
                    f0 f0Var = themeActivity.a;
                    i2 = themeActivity.textSizeRow;
                    f0Var.h(i2, new Object());
                    f0 f0Var2 = themeActivity.a;
                    i3 = themeActivity.bubbleRadiusRow;
                    f0Var2.h(i3, new Object());
                }
                if (themeActivity.c != null) {
                    wtb O0 = xtb.O0("Blue");
                    wtb B0 = xtb.B0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = xtb.n;
                    vtb vtbVar = (vtb) sparseArray.get(b2);
                    if (vtbVar != null) {
                        rtb rtbVar = new rtb();
                        rtbVar.c = "d";
                        rtbVar.a = "Blue_99_wp.jpg";
                        rtbVar.b = "Blue_99_wp.jpg";
                        vtbVar.y = rtbVar;
                        O0.v(rtbVar);
                    }
                    if (O0 == B0) {
                        if (O0.Z == b2) {
                            xtb.s1(true);
                            break;
                        } else {
                            xtb.I1(B0, themeActivity.f == 1, b2, null);
                            themeActivity.a.g(themeActivity.r0);
                            break;
                        }
                    } else {
                        O0.u(b2);
                        xtb.x1(O0, true, false, true, false, false);
                        themeActivity.c.I1(O0, null);
                        themeActivity.c.C0(0);
                        break;
                    }
                }
                break;
            default:
                nwb nwbVar = ((rvb) obj).a;
                wtb wtbVar = nwbVar.g0;
                xtb.j0(wtbVar, nwbVar.w, true);
                xtb.o();
                xtb.r1(false, false);
                es7.e().k(es7.w4, wtbVar, Boolean.valueOf(nwbVar.h0), null, -1);
                nwbVar.finishFragment();
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        ogb ogbVar = (ogb) this.b;
        ohb ohbVar = ogbVar.a;
        eb9 eb9Var = ohbVar.P0;
        int i = ohbVar.c;
        if (eb9Var != null) {
            eb9Var.g(true);
        }
        if (ohbVar.q0()) {
            ohbVar.s.d();
        }
        if (ohbVar.H1 == null || ohbVar.C0 == null) {
            return;
        }
        ohbVar.R1 = false;
        ohbVar.S1 = false;
        gd1 gd1Var = ohbVar.D0;
        if (gd1Var != null) {
            gd1Var.g(false);
        }
        if (j <= 800) {
            ohbVar.f(false, true);
            ohbVar.d0(false);
            ohbVar.K0.b(false, true);
            eb9 eb9Var2 = ohbVar.P0;
            if (eb9Var2 != null) {
                eb9Var2.g(true);
            }
            try {
                ohbVar.H1.delete();
                ohbVar.H1 = null;
            } catch (Exception e) {
                ve4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            }
            return;
        }
        ohbVar.i0(false, true);
        wdb o = wdb.o(ohbVar.H1, str, j);
        o.J0 = ohbVar.w0;
        o.K0 = ohbVar.x0;
        o.A();
        ohbVar.f(false, true);
        ohbVar.d0(false);
        ohbVar.K0.b(false, true);
        eb9 eb9Var3 = ohbVar.P0;
        if (eb9Var3 != null) {
            eb9Var3.g(true);
        }
        if (!ohbVar.B0.i()) {
            ohbVar.L1 = o;
            ufb.a(i, o);
            ohbVar.M1 = false;
            int videoWidth = ohbVar.C0.getVideoWidth();
            int videoHeight = ohbVar.C0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                wdb wdbVar = ohbVar.L1;
                wdbVar.k0 = videoWidth;
                wdbVar.l0 = videoHeight;
                wdbVar.z();
            }
            ohbVar.K(new mgb(ogbVar, (byte) 3), 0L);
            return;
        }
        ohbVar.H1 = null;
        o.P = 1.0f;
        if (ohbVar.B0.l(o)) {
            wdb a = wdb.a(ohbVar.B0.getLayout(), ohbVar.B0.getContent());
            ohbVar.L1 = a;
            ufb.a(i, a);
            ohbVar.M1 = false;
            int videoWidth2 = ohbVar.C0.getVideoWidth();
            int videoHeight2 = ohbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                wdb wdbVar2 = ohbVar.L1;
                wdbVar2.k0 = videoWidth2;
                wdbVar2.l0 = videoHeight2;
                wdbVar2.z();
            }
        }
        ohbVar.m0(true);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                g71 g71Var = (g71) obj2;
                yjb yjbVar = (yjb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < yjbVar.a.size(); i++) {
                    xjb xjbVar = (xjb) yjbVar.a.get(i);
                    e9b e9bVar = new e9b();
                    e9bVar.a = xjbVar.a;
                    e9bVar.b = xjbVar.d;
                    e9bVar.c = xjbVar.e;
                    e9bVar.d = xjbVar.b;
                    e9bVar.e = xjbVar.c;
                    arrayList.add(e9bVar);
                }
                g71Var.a(arrayList);
                break;
            default:
                f9b f9bVar = (f9b) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    ve4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((cq5) list.get(0)).c;
                    String[] strArr = n1f.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        n1f.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    f9bVar.d0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((cq5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(f9bVar.d0);
                    sb.append(" ");
                    dn9.s(((cq5) list.get(0)).a, sb);
                    sx3.g(f9bVar.d0);
                    break;
                }
                break;
        }
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        hib hibVar = (hib) this.b;
        fu5 I0 = ol.I0(e9dVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hibVar.w.getLayoutParams();
        marginLayoutParams.topMargin = hibVar.c ? 0 : e9dVar.d();
        marginLayoutParams.bottomMargin = hibVar.c ? e9dVar.a.f(2).d : e9dVar.a();
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        vhb vhbVar = hibVar.s;
        if (vhbVar != null) {
            vhbVar.requestLayout();
        }
        whb whbVar = hibVar.w;
        if (whbVar != null) {
            whbVar.requestLayout();
        }
        return e9d.b;
    }

    @Override // lqa
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        dn9.d(recyclerView);
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    private final void m(ImageReceiver imageReceiver) {
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void l(int i, Drawable drawable) {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
