// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xj5 extends fg9 {
    public final Context c;
    public final /* synthetic */ zj5 d;

    public xj5(zj5 zj5Var, Context context) {
        this.d = zj5Var;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 0;
    }

    @Override // lg9
    public final int b() {
        return this.d.H;
    }

    @Override // lg9
    public final int d(int i) {
        zj5 zj5Var = this.d;
        if ((i >= zj5Var.F && i < zj5Var.G) || i == zj5Var.K) {
            return 0;
        }
        if (i == zj5Var.E || i == zj5Var.I) {
            return 4;
        }
        if (i == zj5Var.y || i == zj5Var.L) {
            return 1;
        }
        return i == zj5Var.J ? 5 : 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2;
        zj5 zj5Var = this.d;
        boolean z = zj5Var.O;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        if (i3 == 0) {
            qdb qdbVar = (qdb) view;
            if (i == zj5Var.K) {
                qdbVar.b(false, false);
                qdbVar.d(zj5Var.r, false, false);
                qdbVar.setDeleteAction(new tg5(this, (byte) 9));
                return;
            }
            i2 = ((e) zj5Var).currentAccount;
            ArrayList t0 = sy6.d0(i2).t0(zj5Var.f0());
            int i4 = i - zj5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            qdbVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            qdbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = zj5Var.r;
            qdbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : zj5Var.e0(zj5Var.w) != null ? zj5Var.e0(zj5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != zj5Var.y) {
                if (i == zj5Var.L) {
                    ((qvb) view).setText(ki6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = ki6.M0(z ? 2131752088 : 2131752073, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((qvb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new pj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((qvb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                cg4.g(e, true);
                ((qvb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == zj5Var.I) {
                ((yl5) view).setText(ki6.M0(2131754427, null));
                return;
            } else {
                ((yl5) view).setText(ki6.M0(z ? 2131752089 : 2131752074, null));
                return;
            }
        }
        if (i3 == 5) {
            wj5 wj5Var = (wj5) view;
            boolean z2 = zj5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = zj5Var.r;
            wj5Var.b = z2;
            yw3 yw3Var = wj5Var.a;
            TextWatcher textWatcher = wj5Var.f;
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

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View qdbVar;
        Context context = this.c;
        if (i == 0) {
            qdbVar = new qdb(context, 3);
            izb.h(gyb.X5, null, qdbVar);
        } else if (i == 1) {
            qdbVar = new qvb(context);
        } else if (i != 5) {
            qdbVar = new yl5(context);
            izb.h(gyb.X5, null, qdbVar);
        } else {
            zj5 zj5Var = this.d;
            wj5 wj5Var = new wj5(zj5Var, context);
            zj5Var.P = wj5Var;
            qdbVar = wj5Var;
        }
        qdbVar.setLayoutParams(new tg9(-1, -2));
        return new qf9(qdbVar);
    }
}
