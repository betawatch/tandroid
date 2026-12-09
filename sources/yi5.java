// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yi5 extends gf9 {
    public final Context c;
    public final /* synthetic */ aj5 d;

    public yi5(aj5 aj5Var, Context context) {
        this.d = aj5Var;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 0;
    }

    @Override // mf9
    public final int b() {
        return this.d.H;
    }

    @Override // mf9
    public final int d(int i) {
        aj5 aj5Var = this.d;
        if ((i >= aj5Var.F && i < aj5Var.G) || i == aj5Var.K) {
            return 0;
        }
        if (i == aj5Var.E || i == aj5Var.I) {
            return 4;
        }
        if (i == aj5Var.y || i == aj5Var.L) {
            return 1;
        }
        return i == aj5Var.J ? 5 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2;
        aj5 aj5Var = this.d;
        boolean z = aj5Var.O;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        if (i3 == 0) {
            bcb bcbVar = (bcb) view;
            if (i == aj5Var.K) {
                bcbVar.b(false, false);
                bcbVar.d(aj5Var.r, false, false);
                bcbVar.setDeleteAction(new tf5(this, (byte) 8));
                return;
            }
            i2 = ((e) aj5Var).currentAccount;
            ArrayList t0 = dy6.d0(i2).t0(aj5Var.e0());
            int i4 = i - aj5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            bcbVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            bcbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = aj5Var.r;
            bcbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : aj5Var.d0(aj5Var.w) != null ? aj5Var.d0(aj5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != aj5Var.y) {
                if (i == aj5Var.L) {
                    ((wtb) view).setText(kh6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = kh6.M0(z ? 2131752087 : 2131752072, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((wtb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new pj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((wtb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                mf4.g(e, true);
                ((wtb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == aj5Var.I) {
                ((zk5) view).setText(kh6.M0(2131754427, null));
                return;
            } else {
                ((zk5) view).setText(kh6.M0(z ? 2131752088 : 2131752073, null));
                return;
            }
        }
        if (i3 == 5) {
            xi5 xi5Var = (xi5) view;
            boolean z2 = aj5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = aj5Var.r;
            xi5Var.b = z2;
            jw3 jw3Var = xi5Var.a;
            TextWatcher textWatcher = xi5Var.f;
            jw3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                jw3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                jw3Var.setText(str);
                jw3Var.setSelection(str.length());
            }
            jw3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View bcbVar;
        Context context = this.c;
        if (i == 0) {
            bcbVar = new bcb(context, 3);
            lxb.h(nwb.d6, null, bcbVar);
        } else if (i == 1) {
            bcbVar = new wtb(context);
        } else if (i != 5) {
            bcbVar = new zk5(context);
            lxb.h(nwb.d6, null, bcbVar);
        } else {
            aj5 aj5Var = this.d;
            xi5 xi5Var = new xi5(aj5Var, context);
            aj5Var.P = xi5Var;
            bcbVar = xi5Var;
        }
        bcbVar.setLayoutParams(new uf9(-1, -2));
        return new re9(bcbVar);
    }
}
