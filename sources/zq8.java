// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class zq8 {
    public static int a(xa7 xa7Var) {
        if (xa7Var.D == 17) {
            TLRPC.Message message = xa7Var.k;
            int i = xa7Var.K1;
            TLRPC.MessageMedia s1 = xa7.s1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(s1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(s1) : null);
            if (tL_messageMediaPoll != null) {
                ojc ojcVar = tL_messageMediaPoll.poll;
                int i2 = ojcVar.closed ? 8 : 0;
                if (ojcVar.subscribers_only) {
                    hfc hfcVar = message.fwd_from;
                    tub O0 = gj7.w1(i).O0(Long.valueOf(-(hfcVar != null ? fj3.n(hfcVar.from_id) : xa7.E0(xa7Var.k))));
                    if (O0 != null) {
                        if (O0.left || O0.kicked) {
                            i2 |= 1;
                        }
                        hfc hfcVar2 = message.fwd_from;
                        if ((hfcVar2 != null ? hfcVar2.date : message.date) - O0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = tL_messageMediaPoll.poll.countries_iso2;
                if (arrayList == null || arrayList.isEmpty()) {
                    return i2;
                }
                return !tL_messageMediaPoll.poll.countries_iso2.contains((String) gj7.w1(i).r4.f0.g) ? i2 | 4 : i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, xa7 xa7Var) {
        if (xa7Var.D == 17) {
            TLRPC.Message message = xa7Var.k;
            int i2 = xa7Var.K1;
            TLRPC.MessageMedia s1 = xa7.s1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(s1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(s1) : null);
            if (tL_messageMediaPoll != null) {
                if (esg.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        String str = arrayList2.get(i3);
                        i3++;
                        String str2 = str;
                        String i0 = ki6.i0(2131750439, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        return nm.X2(ki6.a0(null, null, z ? 2131746681 : 2131746678, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i4 = 0; i4 < arrayList.size() - 1; i4++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i4));
                    }
                    return nm.X2(ki6.a0(null, null, z ? 2131746680 : 2131746677, stringBuffer, h50.g(1, arrayList)));
                }
                if (esg.a(i, 1)) {
                    hfc hfcVar = message.fwd_from;
                    return nm.X2(ki6.a0(null, null, 2131746682, fj3.t(gj7.w1(i2).O0(Long.valueOf(-(hfcVar != null ? fj3.n(hfcVar.from_id) : xa7.E0(xa7Var.k)))))));
                }
                if (esg.a(i, 2)) {
                    return nm.X2(ki6.M0(2131746679, null));
                }
            }
        }
        return null;
    }
}
