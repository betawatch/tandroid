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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vbb extends sd9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ zbb r;

    public vbb(zbb zbbVar, Context context) {
        this.r = zbbVar;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override // yd9
    public final int b() {
        return this.h;
    }

    @Override // yd9
    public final int d(int i) {
        zbb zbbVar = this.r;
        if (zbbVar.M1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zbbVar.I1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // yd9
    public final void f() {
        int i;
        int i2;
        int i3;
        zbb zbbVar = this.r;
        if (zbbVar.M1 != null) {
            int measuredWidth = zbbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pl.q.x;
            }
            int M = measuredWidth / pl.M(72.0f);
            this.d = M;
            zbbVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < zbbVar.M1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) zbbVar.M1.get(i4);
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
            ArrayList arrayList = zbbVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zbbVar.I1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = zbbVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = zbbVar.I1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // yd9
    public final void s(int i) {
        ArrayList arrayList = this.r.O1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        View view = ue9Var.a;
        zbb zbbVar = this.r;
        ArrayList arrayList = zbbVar.M1;
        if (arrayList == null) {
            if (zbbVar.N1 != null) {
                ((eab) view).setSticker((dea) zbbVar.O1.get(i));
                return;
            }
            if (ue9Var.f != 3) {
                eab eabVar = (eab) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zbbVar.I1;
                if (tL_messages_stickerSet != null) {
                    eabVar.d(tL_messages_stickerSet.documents.get(i), null, zbbVar.I1, null, zbbVar.X1, zbbVar.H1);
                    eabVar.K.setOnClickListener(new o39(this, eabVar, (byte) 27));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = ue9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((eab) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((x44) view).setHeight(pl.M(82.0f));
        } else if (i2 == 2) {
            ((hb4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        zbb zbbVar = this.r;
        Context context = this.c;
        if (i == 0) {
            ubb ubbVar = new ubb(this, context, zbbVar.H0);
            ubbVar.getImageView().m0(7);
            frameLayout = ubbVar;
        } else if (i == 1) {
            frameLayout = new x44(context);
        } else if (i == 2) {
            frameLayout = new hb4(8, zbbVar.H0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            hvb hvbVar = zbbVar.H0;
            tbb tbbVar = new tbb(context);
            tbbVar.a = hvbVar;
            View view = new View(context);
            tbbVar.c = view;
            int M = pl.M(28.0f);
            int i2 = lvb.Ef;
            ShapeDrawable b0 = lvb.b0(M, lvb.p1(0.12f, lvb.v0(i2, hvbVar)));
            tbbVar.b = b0;
            Drawable e = a10.e(context, R.drawable.filled_add_sticker);
            jwb.x(tbbVar, e, i2, hvbVar, PorterDuff.Mode.MULTIPLY);
            qo2 qo2Var = new qo2(b0, e);
            int M2 = pl.M(56.0f);
            int M3 = pl.M(56.0f);
            qo2Var.h = M2;
            qo2Var.n = M3;
            int M4 = pl.M(24.0f);
            int M5 = pl.M(24.0f);
            qo2Var.e = M4;
            qo2Var.f = M5;
            view.setBackground(qo2Var);
            x6f.a(view);
            tbbVar.addView(view, j0f.e(56, 56, 17));
            frameLayout = tbbVar;
        }
        return new dd9(frameLayout);
    }
}
