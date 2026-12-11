// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xi5 extends xe9 {
    public final Context c;
    public final /* synthetic */ zi5 d;

    public xi5(zi5 zi5Var, Context context) {
        this.d = zi5Var;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 0;
    }

    @Override // df9
    public final int b() {
        return this.d.H;
    }

    @Override // df9
    public final int d(int i) {
        zi5 zi5Var = this.d;
        if ((i >= zi5Var.F && i < zi5Var.G) || i == zi5Var.K) {
            return 0;
        }
        if (i == zi5Var.E || i == zi5Var.I) {
            return 4;
        }
        if (i == zi5Var.y || i == zi5Var.L) {
            return 1;
        }
        return i == zi5Var.J ? 5 : 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2;
        zi5 zi5Var = this.d;
        boolean z = zi5Var.O;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        if (i3 == 0) {
            xbb xbbVar = (xbb) view;
            if (i == zi5Var.K) {
                xbbVar.b(false, false);
                xbbVar.d(zi5Var.r, false, false);
                xbbVar.setDeleteAction(new tf5(this, (byte) 9));
                return;
            }
            i2 = ((e) zi5Var).currentAccount;
            ArrayList t0 = rx6.d0(i2).t0(zi5Var.f0());
            int i4 = i - zi5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            xbbVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            xbbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = zi5Var.r;
            xbbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : zi5Var.e0(zi5Var.w) != null ? zi5Var.e0(zi5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != zi5Var.y) {
                if (i == zi5Var.L) {
                    ((rtb) view).setText(jh6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = jh6.M0(z ? 2131752088 : 2131752073, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((rtb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new oj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((rtb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                lf4.g(e, true);
                ((rtb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == zi5Var.I) {
                ((yk5) view).setText(jh6.M0(2131754427, null));
                return;
            } else {
                ((yk5) view).setText(jh6.M0(z ? 2131752089 : 2131752074, null));
                return;
            }
        }
        if (i3 == 5) {
            wi5 wi5Var = (wi5) view;
            boolean z2 = zi5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = zi5Var.r;
            wi5Var.b = z2;
            hw3 hw3Var = wi5Var.a;
            TextWatcher textWatcher = wi5Var.f;
            hw3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                hw3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                hw3Var.setText(str);
                hw3Var.setSelection(str.length());
            }
            hw3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View xbbVar;
        Context context = this.c;
        if (i == 0) {
            xbbVar = new xbb(context, 3);
            hxb.h(jwb.d6, null, xbbVar);
        } else if (i == 1) {
            xbbVar = new rtb(context);
        } else if (i != 5) {
            xbbVar = new yk5(context);
            hxb.h(jwb.d6, null, xbbVar);
        } else {
            zi5 zi5Var = this.d;
            wi5 wi5Var = new wi5(zi5Var, context);
            zi5Var.P = wi5Var;
            xbbVar = wi5Var;
        }
        xbbVar.setLayoutParams(new lf9(-1, -2));
        return new ie9(xbbVar);
    }
}
