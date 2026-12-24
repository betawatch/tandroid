// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wp5 extends to9 {
    public final Context c;
    public final /* synthetic */ yp5 d;

    public wp5(yp5 yp5Var, Context context) {
        this.d = yp5Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 0;
    }

    @Override // zo9
    public final int b() {
        return this.d.K;
    }

    @Override // zo9
    public final int d(int i) {
        yp5 yp5Var = this.d;
        if ((i >= yp5Var.I && i < yp5Var.J) || i == yp5Var.N) {
            return 0;
        }
        if (i == yp5Var.H || i == yp5Var.L) {
            return 4;
        }
        if (i == yp5Var.y || i == yp5Var.O) {
            return 1;
        }
        return i == yp5Var.M ? 5 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2;
        yp5 yp5Var = this.d;
        boolean z = yp5Var.R;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        if (i3 == 0) {
            gnb gnbVar = (gnb) view;
            if (i == yp5Var.N) {
                gnbVar.b(false, false);
                gnbVar.d(yp5Var.r, false, false);
                gnbVar.setDeleteAction(new e95(this, (byte) 11));
                return;
            }
            i2 = ((e) yp5Var).currentAccount;
            ArrayList u0 = x57.e0(i2).u0(yp5Var.l0());
            int i4 = i - yp5Var.I;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i4);
            gnbVar.d((TLRPC.TL_messages_stickerSet) u0.get(i4), i4 != u0.size() - 1, false);
            gnbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = yp5Var.r;
            gnbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : yp5Var.k0(yp5Var.w) != null ? yp5Var.k0(yp5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != yp5Var.y) {
                if (i == yp5Var.O) {
                    ((s5c) view).setText(xo6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = xo6.M0(z ? 2131752052 : 2131752037, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((s5c) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new qk(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((s5c) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                tk4.g(e, true);
                ((s5c) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == yp5Var.L) {
                ((xr5) view).setText(xo6.M0(2131754427, null));
                return;
            } else {
                ((xr5) view).setText(xo6.M0(z ? 2131752053 : 2131752038, null));
                return;
            }
        }
        if (i3 == 5) {
            vp5 vp5Var = (vp5) view;
            boolean z2 = yp5Var.N > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = yp5Var.r;
            vp5Var.b = z2;
            t04 t04Var = vp5Var.a;
            TextWatcher textWatcher = vp5Var.f;
            t04Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                t04Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                t04Var.setText(str);
                t04Var.setSelection(str.length());
            }
            t04Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View gnbVar;
        Context context = this.c;
        if (i == 0) {
            gnbVar = new gnb(context, 3);
            n9c.h(l8c.X5, null, gnbVar);
        } else if (i == 1) {
            gnbVar = new s5c(context);
        } else if (i != 5) {
            gnbVar = new xr5(context);
            n9c.h(l8c.X5, null, gnbVar);
        } else {
            yp5 yp5Var = this.d;
            vp5 vp5Var = new vp5(yp5Var, context);
            yp5Var.S = vp5Var;
            gnbVar = vp5Var;
        }
        gnbVar.setLayoutParams(new hp9(-1, -2));
        return new eo9(gnbVar);
    }
}
