// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wcb extends xe9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ adb r;

    public wcb(adb adbVar, Context context) {
        this.r = adbVar;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override // df9
    public final int b() {
        return this.h;
    }

    @Override // df9
    public final int d(int i) {
        adb adbVar = this.r;
        if (adbVar.M1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = adbVar.I1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // df9
    public final void f() {
        int i;
        int i2;
        int i3;
        adb adbVar = this.r;
        if (adbVar.M1 != null) {
            int measuredWidth = adbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = am.q.x;
            }
            int M = measuredWidth / am.M(72.0f);
            this.d = M;
            adbVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < adbVar.M1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) adbVar.M1.get(i4);
                List list = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                if (list != null) {
                    list = list.subList(0, Math.min(list.size(), this.d));
                }
                if (list != null && (!list.isEmpty() || stickerSetCovered.cover != null)) {
                    this.n++;
                    sparseArray2.put(this.h, stickerSetCovered);
                    int i5 = this.h;
                    this.h = i5 + 1;
                    sparseArray.put(i5, Integer.valueOf(i4));
                    int i6 = this.h / this.d;
                    if (list.isEmpty()) {
                        sparseArray.put(this.h, stickerSetCovered.cover);
                        i = 1;
                    } else {
                        i = (int) Math.ceil(list.size() / this.d);
                        for (int i7 = 0; i7 < list.size(); i7++) {
                            sparseArray.put(this.h + i7, list.get(i7));
                        }
                    }
                    int i8 = 0;
                    while (true) {
                        i2 = this.d * i;
                        i3 = this.h;
                        if (i8 >= i2) {
                            break;
                        }
                        sparseArray2.put(i3 + i8, stickerSetCovered);
                        i8++;
                    }
                    this.h = i2 + i3;
                }
            }
        } else {
            ArrayList arrayList = adbVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = adbVar.I1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = adbVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = adbVar.I1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // df9
    public final void r(int i) {
        ArrayList arrayList = this.r.O1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.r(i);
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        View view = zf9Var.a;
        adb adbVar = this.r;
        ArrayList arrayList = adbVar.M1;
        if (arrayList == null) {
            if (adbVar.N1 != null) {
                ((ebb) view).setSticker((bfa) adbVar.O1.get(i));
                return;
            }
            if (zf9Var.f != 3) {
                ebb ebbVar = (ebb) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = adbVar.I1;
                if (tL_messages_stickerSet != null) {
                    ebbVar.d(tL_messages_stickerSet.documents.get(i), null, adbVar.I1, null, adbVar.X1, adbVar.H1);
                    ebbVar.K.setOnClickListener(new gx8(this, ebbVar, (byte) 28));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = zf9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((ebb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((d54) view).setHeight(am.M(82.0f));
        } else if (i2 == 2) {
            ((ob4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        adb adbVar = this.r;
        Context context = this.c;
        if (i == 0) {
            vcb vcbVar = new vcb(this, context, adbVar.H0);
            vcbVar.getImageView().m0(7);
            frameLayout = vcbVar;
        } else if (i == 1) {
            frameLayout = new d54(context);
        } else if (i == 2) {
            frameLayout = new ob4(8, adbVar.H0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            ewb ewbVar = adbVar.H0;
            ucb ucbVar = new ucb(context);
            ucbVar.a = ewbVar;
            View view = new View(context);
            ucbVar.c = view;
            int M = am.M(28.0f);
            int i2 = jwb.Ef;
            ShapeDrawable b0 = jwb.b0(M, jwb.r1(0.12f, jwb.w0(i2, ewbVar)));
            ucbVar.b = b0;
            Drawable e = j10.e(context, R.drawable.filled_add_sticker);
            hxb.x(ucbVar, e, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
            zo2 zo2Var = new zo2(b0, e);
            int M2 = am.M(56.0f);
            int M3 = am.M(56.0f);
            zo2Var.h = M2;
            zo2Var.n = M3;
            int M4 = am.M(24.0f);
            int M5 = am.M(24.0f);
            zo2Var.e = M4;
            zo2Var.f = M5;
            view.setBackground(zo2Var);
            n7f.a(view);
            ucbVar.addView(view, b1f.e(56, 56, 17));
            frameLayout = ucbVar;
        }
        return new ie9(frameLayout);
    }
}
