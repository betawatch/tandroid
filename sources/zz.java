// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zz(ep7 ep7Var, long j, or0 or0Var) {
        this.a = (byte) 4;
        this.c = ep7Var;
        this.b = j;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                k00 k00Var = (k00) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = k00Var.e2;
                k00Var.U1.setLoading(false);
                k00Var.t2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    s41 s41Var = new s41(k00Var.getContext(), k00Var.K0);
                    s41Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = on6.M0(z ? 2131750234 : 2131750233, null);
                    TextView textView = s41Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(cm.o());
                    String a0 = on6.a0(null, null, 2131750269, Integer.valueOf(k00Var.f2.d.gifts_per_round));
                    TextView textView2 = s41Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    k00Var.X0();
                    w41.f(frameLayout, s41Var, 2750).j();
                    afb.v(k00Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    k00Var.X0();
                    new d51(frameLayout, k00Var.K0).Q(R.raw.error, 36, on6.a0(null, null, 2131743400, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    ws2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    d51.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    ws2.d(2, -j, eVar);
                    break;
                }
            case 2:
                i45 i45Var = (i45) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = i45Var.e;
                if (tL_StarGiftAuctionState != null) {
                    i45Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    i45Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        i45Var.j(j2, new pnc((Object) i45Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
                        break;
                    } else {
                        i45Var.f(j2, tL_StarGiftAuctionState);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.G1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    cm.f3(new ei2((Object) launchActivity, (Object) l, this.b, (byte) 28));
                    break;
                }
                break;
            default:
                ep7 ep7Var = (ep7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    ep7Var.e3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zz(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
