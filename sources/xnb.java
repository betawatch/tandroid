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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xnb extends no9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ bob r;

    public xnb(bob bobVar, Context context) {
        this.r = bobVar;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override // to9
    public final int b() {
        return this.h;
    }

    @Override // to9
    public final int d(int i) {
        bob bobVar = this.r;
        if (bobVar.P1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = bobVar.L1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // to9
    public final void f() {
        int i;
        int i2;
        int i3;
        bob bobVar = this.r;
        if (bobVar.P1 != null) {
            int measuredWidth = bobVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = an.q.x;
            }
            int M = measuredWidth / an.M(72.0f);
            this.d = M;
            bobVar.F1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < bobVar.P1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) bobVar.P1.get(i4);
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
            ArrayList arrayList = bobVar.R1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = bobVar.L1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = bobVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = bobVar.L1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // to9
    public final void s(int i) {
        ArrayList arrayList = this.r.R1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        View view = pp9Var.a;
        bob bobVar = this.r;
        ArrayList arrayList = bobVar.P1;
        if (arrayList == null) {
            if (bobVar.Q1 != null) {
                ((fmb) view).setSticker((ppa) bobVar.R1.get(i));
                return;
            }
            if (pp9Var.f != 3) {
                fmb fmbVar = (fmb) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = bobVar.L1;
                if (tL_messages_stickerSet != null) {
                    fmbVar.d(tL_messages_stickerSet.documents.get(i), null, bobVar.L1, null, bobVar.a2, bobVar.K1);
                    fmbVar.N.setOnClickListener(new n69(this, fmbVar, (byte) 27));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = pp9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((fmb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((o94) view).setHeight(an.M(82.0f));
        } else if (i2 == 2) {
            ((pg4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        bob bobVar = this.r;
        Context context = this.c;
        if (i == 0) {
            wnb wnbVar = new wnb(this, context, bobVar.K0);
            wnbVar.getImageView().l0(7);
            frameLayout = wnbVar;
        } else if (i == 1) {
            frameLayout = new o94(context);
        } else if (i == 2) {
            frameLayout = new pg4(8, bobVar.K0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            krd krdVar = bobVar.K0;
            vnb vnbVar = new vnb(context);
            vnbVar.a = krdVar;
            View view = new View(context);
            vnbVar.c = view;
            int M = an.M(28.0f);
            int i2 = ord.yf;
            ShapeDrawable Z = ord.Z(M, ord.q1(0.12f, ord.u0(i2, krdVar)));
            vnbVar.b = Z;
            Drawable e = w50.e(context, R.drawable.filled_add_sticker);
            qsd.x(vnbVar, e, i2, krdVar, PorterDuff.Mode.MULTIPLY);
            kr2 kr2Var = new kr2(Z, e);
            int M2 = an.M(56.0f);
            int M3 = an.M(56.0f);
            kr2Var.h = M2;
            kr2Var.n = M3;
            int M4 = an.M(24.0f);
            int M5 = an.M(24.0f);
            kr2Var.e = M4;
            kr2Var.f = M5;
            view.setBackground(kr2Var);
            m6h.a(view);
            vnbVar.addView(view, tzg.e(56, 56, 17));
            frameLayout = vnbVar;
        }
        return new yn9(frameLayout);
    }
}
