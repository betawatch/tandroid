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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ymb extends on9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ cnb r;

    public ymb(cnb cnbVar, Context context) {
        this.r = cnbVar;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    @Override // un9
    public final int b() {
        return this.h;
    }

    @Override // un9
    public final int d(int i) {
        cnb cnbVar = this.r;
        if (cnbVar.P1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = cnbVar.L1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // un9
    public final void f() {
        int i;
        int i2;
        int i3;
        cnb cnbVar = this.r;
        if (cnbVar.P1 != null) {
            int measuredWidth = cnbVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = an.q.x;
            }
            int M = measuredWidth / an.M(72.0f);
            this.d = M;
            cnbVar.F1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < cnbVar.P1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) cnbVar.P1.get(i4);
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
            ArrayList arrayList = cnbVar.R1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = cnbVar.L1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = cnbVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = cnbVar.L1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // un9
    public final void s(int i) {
        ArrayList arrayList = this.r.R1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        View view = qo9Var.a;
        cnb cnbVar = this.r;
        ArrayList arrayList = cnbVar.P1;
        if (arrayList == null) {
            if (cnbVar.Q1 != null) {
                ((glb) view).setSticker((qoa) cnbVar.R1.get(i));
                return;
            }
            if (qo9Var.f != 3) {
                glb glbVar = (glb) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = cnbVar.L1;
                if (tL_messages_stickerSet != null) {
                    glbVar.d(tL_messages_stickerSet.documents.get(i), null, cnbVar.L1, null, cnbVar.a2, cnbVar.K1);
                    glbVar.N.setOnClickListener(new o59(this, glbVar, (byte) 27));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = qo9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((glb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((n94) view).setHeight(an.M(82.0f));
        } else if (i2 == 2) {
            ((og4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        cnb cnbVar = this.r;
        Context context = this.c;
        if (i == 0) {
            xmb xmbVar = new xmb(this, context, cnbVar.K0);
            xmbVar.getImageView().l0(7);
            frameLayout = xmbVar;
        } else if (i == 1) {
            frameLayout = new n94(context);
        } else if (i == 2) {
            frameLayout = new og4(8, cnbVar.K0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            bqd bqdVar = cnbVar.K0;
            wmb wmbVar = new wmb(context);
            wmbVar.a = bqdVar;
            View view = new View(context);
            wmbVar.c = view;
            int M = an.M(28.0f);
            int i2 = fqd.yf;
            ShapeDrawable Z = fqd.Z(M, fqd.q1(0.12f, fqd.u0(i2, bqdVar)));
            wmbVar.b = Z;
            Drawable e = w50.e(context, R.drawable.filled_add_sticker);
            hrd.x(wmbVar, e, i2, bqdVar, PorterDuff.Mode.MULTIPLY);
            jr2 jr2Var = new jr2(Z, e);
            int M2 = an.M(56.0f);
            int M3 = an.M(56.0f);
            jr2Var.h = M2;
            jr2Var.n = M3;
            int M4 = an.M(24.0f);
            int M5 = an.M(24.0f);
            jr2Var.e = M4;
            jr2Var.f = M5;
            view.setBackground(jr2Var);
            y4h.a(view);
            wmbVar.addView(view, hyg.e(56, 56, 17));
            frameLayout = wmbVar;
        }
        return new zm9(frameLayout);
    }
}
