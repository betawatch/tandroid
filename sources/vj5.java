// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vj5 extends dg9 {
    public final Context c;
    public final /* synthetic */ xj5 d;

    public vj5(xj5 xj5Var, Context context) {
        this.d = xj5Var;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f == 0;
    }

    @Override // jg9
    public final int b() {
        return this.d.H;
    }

    @Override // jg9
    public final int d(int i) {
        xj5 xj5Var = this.d;
        if ((i >= xj5Var.F && i < xj5Var.G) || i == xj5Var.K) {
            return 0;
        }
        if (i == xj5Var.E || i == xj5Var.I) {
            return 4;
        }
        if (i == xj5Var.y || i == xj5Var.L) {
            return 1;
        }
        return i == xj5Var.J ? 5 : 0;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2;
        xj5 xj5Var = this.d;
        boolean z = xj5Var.O;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        if (i3 == 0) {
            odb odbVar = (odb) view;
            if (i == xj5Var.K) {
                odbVar.b(false, false);
                odbVar.d(xj5Var.r, false, false);
                odbVar.setDeleteAction(new rg5(this, (byte) 9));
                return;
            }
            i2 = ((e) xj5Var).currentAccount;
            ArrayList t0 = qy6.d0(i2).t0(xj5Var.f0());
            int i4 = i - xj5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            odbVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            odbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = xj5Var.r;
            odbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : xj5Var.e0(xj5Var.w) != null ? xj5Var.e0(xj5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != xj5Var.y) {
                if (i == xj5Var.L) {
                    ((ovb) view).setText(ii6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = ii6.M0(z ? 2131752088 : 2131752073, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((ovb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new pj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((ovb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                cg4.g(e, true);
                ((ovb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == xj5Var.I) {
                ((wl5) view).setText(ii6.M0(2131754427, null));
                return;
            } else {
                ((wl5) view).setText(ii6.M0(z ? 2131752089 : 2131752074, null));
                return;
            }
        }
        if (i3 == 5) {
            uj5 uj5Var = (uj5) view;
            boolean z2 = xj5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = xj5Var.r;
            uj5Var.b = z2;
            yw3 yw3Var = uj5Var.a;
            TextWatcher textWatcher = uj5Var.f;
            yw3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                yw3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                yw3Var.setText(str);
                yw3Var.setSelection(str.length());
            }
            yw3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View odbVar;
        Context context = this.c;
        if (i == 0) {
            odbVar = new odb(context, 3);
            gzb.h(eyb.X5, null, odbVar);
        } else if (i == 1) {
            odbVar = new ovb(context);
        } else if (i != 5) {
            odbVar = new wl5(context);
            gzb.h(eyb.X5, null, odbVar);
        } else {
            xj5 xj5Var = this.d;
            uj5 uj5Var = new uj5(xj5Var, context);
            xj5Var.P = uj5Var;
            odbVar = uj5Var;
        }
        odbVar.setLayoutParams(new rg9(-1, -2));
        return new of9(odbVar);
    }
}
