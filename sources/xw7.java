// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xw7 {
    public final byte a;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public long i;
    public final int j;
    public boolean k;
    public final String l;
    public final int m;

    /* JADX WARN: Multi-variable type inference failed */
    public xw7(int i, int i2, boolean z, int i3, long j, long j2, long j3, long j4, int i4, String str, int i5) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = i3;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
        this.j = i4;
        this.l = TextUtils.isEmpty(str) ? null : str;
        this.m = i5;
    }

    public static String a(tbd tbdVar) {
        if (tbdVar instanceof zbd) {
            return ((zbd) tbdVar).counterparty_address;
        }
        if (tbdVar instanceof xbd) {
            return ((xbd) tbdVar).counterparty_address;
        }
        if (tbdVar instanceof ybd) {
            return ((ybd) tbdVar).counterparty_address;
        }
        if (tbdVar instanceof acd) {
            return ((acd) tbdVar).counterparty_address;
        }
        if (tbdVar instanceof bcd) {
            return ((bcd) tbdVar).counterparty_address;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xw7 c(TL_wallet.walletTransaction wallettransaction) {
        int i;
        long j;
        bvd bvdVar;
        if (wallettransaction == null) {
            return null;
        }
        hcd hcdVar = wallettransaction.peer;
        if (!(hcdVar instanceof kcd)) {
            return null;
        }
        tbd tbdVar = ((kcd) hcdVar).action;
        if (tbdVar instanceof ubd) {
            long j2 = wallettransaction.amount;
            int i2 = (j2 > 0 || (j2 == 0 && !wallettransaction.incoming)) ? 1 : 0;
            long abs = Math.abs(j2);
            if (i2 != 0 && wallettransaction.amount > 0 && (bvdVar = wallettransaction.nft) != null) {
                cwc cwcVar = bvdVar.gift;
                if (cwcVar instanceof kxc) {
                    i = ww7.h((kxc) cwcVar);
                    if (i > 0 || i >= 10000) {
                        j = 0;
                    } else {
                        abs = new BigDecimal(wallettransaction.amount).multiply(BigDecimal.valueOf(10000L)).divide(BigDecimal.valueOf(10000 - i), 0, RoundingMode.HALF_UP).longValue();
                        j = abs - wallettransaction.amount;
                    }
                    return new xw7(i2, R.drawable.wallet_transaction_swap, true, i2 == 0 ? wallettransaction.amount > 0 ? 0 : -1 : 1, wallettransaction.amount, abs, j, 0L, 0, null, i2 == 0 ? 2131749403 : 2131749395);
                }
            }
            i = -1;
            if (i > 0) {
            }
            j = 0;
            return new xw7(i2, R.drawable.wallet_transaction_swap, true, i2 == 0 ? wallettransaction.amount > 0 ? 0 : -1 : 1, wallettransaction.amount, abs, j, 0L, 0, null, i2 == 0 ? 2131749403 : 2131749395);
        }
        if (tbdVar instanceof vbd) {
            vbd vbdVar = (vbd) tbdVar;
            boolean hasFlag = TLObject.hasFlag(vbdVar.flags, 1);
            long j3 = wallettransaction.amount;
            if (!hasFlag) {
                return new xw7(3, R.drawable.wallet_transaction_out, false, -1, j3, vbdVar.new_price, 0L, 0L, 0, null, 0);
            }
            xw7 xw7Var = new xw7(9, R.drawable.wallet_transaction_reprice, true, 0, j3, vbdVar.new_price, 0L, 0L, 0, null, 0);
            xw7Var.i = vbdVar.old_price;
            return xw7Var;
        }
        if (tbdVar instanceof wbd) {
            return new xw7(4, R.drawable.wallet_transaction_in, true, 1, wallettransaction.amount, 0L, 0L, 0L, 0, null, 0);
        }
        if (tbdVar instanceof zbd) {
            zbd zbdVar = (zbd) tbdVar;
            long j4 = wallettransaction.amount;
            return new xw7(5, R.drawable.wallet_transaction_out, false, 0, -(j4 != 0 ? Math.abs(j4) : zbdVar.amount), zbdVar.price, zbdVar.service_fee, 0L, zbdVar.expires_at, zbdVar.counterparty_address, 2131742363);
        }
        if (tbdVar instanceof xbd) {
            xbd xbdVar = (xbd) tbdVar;
            boolean z = xbdVar.buyer;
            long j5 = wallettransaction.amount;
            if (z) {
                return new xw7(0, R.drawable.wallet_transaction_swap, true, 1, -(j5 != 0 ? Math.abs(j5) : xbdVar.price + xbdVar.service_fee), xbdVar.price, xbdVar.service_fee, 0L, 0, xbdVar.counterparty_address, 2131749395);
            }
            return new xw7(2, R.drawable.wallet_transaction_swap, true, 0, j5 != 0 ? Math.abs(j5) : xbdVar.price, xbdVar.price, xbdVar.service_fee, 0L, 0, xbdVar.counterparty_address, 2131749403);
        }
        if (tbdVar instanceof ybd) {
            ybd ybdVar = (ybd) tbdVar;
            xw7 d = d(6, wallettransaction, ybdVar.refund_amount, ybdVar.price, ybdVar.fine, ybdVar.counterparty_address);
            d.k = (ybdVar.flags & 4) != 0;
            return d;
        }
        if (tbdVar instanceof acd) {
            acd acdVar = (acd) tbdVar;
            return d(7, wallettransaction, acdVar.refund_amount, acdVar.price, 0L, acdVar.counterparty_address);
        }
        if (!(tbdVar instanceof bcd)) {
            return null;
        }
        bcd bcdVar = (bcd) tbdVar;
        return d(8, wallettransaction, bcdVar.refund_amount, bcdVar.price, 0L, bcdVar.counterparty_address);
    }

    public static xw7 d(int i, TL_wallet.walletTransaction wallettransaction, long j, long j2, long j3, String str) {
        long j4 = wallettransaction.amount;
        return new xw7(i, R.drawable.wallet_transaction_in, true, 0, j4 != 0 ? Math.abs(j4) : j, j2, 0L, j3, 0, str, 2131742363);
    }

    public static SpannableStringBuilder f(int i, long j) {
        return oxa.j1(true, md6.a0(null, null, i, "⭐️ " + c.u(j, false)), 0.7f, null);
    }

    public final CharSequence b() {
        byte b = this.a;
        long j = this.e;
        long j2 = this.f;
        switch (b) {
            case 0:
                if (j2 == 0) {
                    j2 = Math.abs(j);
                }
                return f(2131742404, j2);
            case 1:
                if (j != 0) {
                    j2 = Math.abs(j);
                }
                return f(2131742393, j2);
            case 2:
                return f(2131742403, Math.abs(j));
            case 3:
                return j2 != 0 ? f(2131742397, j2) : md6.M0(2131742398, null);
            case 4:
                return md6.M0(2131742396, null);
            case 5:
                return md6.M0(2131742399, null);
            case 6:
                return md6.M0(2131742402, null);
            case 7:
                return md6.M0(2131742401, null);
            case 8:
                return md6.M0(2131742400, null);
            case 9:
                return f(2131742395, j2);
            default:
                return "";
        }
    }

    public final String e() {
        switch (this.a) {
            case 0:
                return md6.M0(2131742390, null);
            case 1:
                return md6.M0(2131742387, null);
            case 2:
                return md6.M0(2131742392, null);
            case 3:
                return md6.M0(2131742389, null);
            case 4:
                return md6.M0(2131742388, null);
            case 5:
                return md6.M0(2131742399, null);
            case 6:
                return md6.M0(2131742402, null);
            case 7:
                return md6.M0(2131742401, null);
            case 8:
                return md6.M0(2131742400, null);
            case 9:
                return md6.M0(2131742391, null);
            default:
                return "";
        }
    }
}
