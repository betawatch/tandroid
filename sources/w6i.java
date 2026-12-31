// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class w6i {
    public static int a(z77 z77Var) {
        if (z77Var.D == 17) {
            fac facVar = z77Var.k;
            int i = z77Var.K1;
            mfc s1 = z77.s1(facVar);
            hgc hgcVar = (hgc) (hgc.class.isInstance(s1) ? (mfc) hgc.class.cast(s1) : null);
            if (hgcVar != null) {
                soc socVar = hgcVar.poll;
                int i2 = socVar.closed ? 8 : 0;
                if (socVar.subscribers_only) {
                    jfc jfcVar = facVar.fwd_from;
                    iqb O0 = gg7.w1(i).O0(Long.valueOf(-(jfcVar != null ? nth.n(jfcVar.from_id) : z77.E0(z77Var.k))));
                    if (O0 != null) {
                        if (O0.left || O0.kicked) {
                            i2 |= 1;
                        }
                        jfc jfcVar2 = facVar.fwd_from;
                        if ((jfcVar2 != null ? jfcVar2.date : facVar.date) - O0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = hgcVar.poll.countries_iso2;
                if (arrayList == null || arrayList.isEmpty()) {
                    return i2;
                }
                return !hgcVar.poll.countries_iso2.contains((String) gg7.w1(i).r4.g0.g) ? i2 | 4 : i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, z77 z77Var) {
        if (z77Var.D == 17) {
            fac facVar = z77Var.k;
            int i2 = z77Var.K1;
            mfc s1 = z77.s1(facVar);
            hgc hgcVar = (hgc) (hgc.class.isInstance(s1) ? (mfc) hgc.class.cast(s1) : null);
            if (hgcVar != null) {
                if (o3h.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(hgcVar.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = hgcVar.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        String str = arrayList2.get(i3);
                        i3++;
                        String str2 = str;
                        String i0 = rf6.i0(2131750439, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = hgcVar.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        return pm.X2(rf6.a0(null, null, z ? 2131746648 : 2131746645, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i4 = 0; i4 < arrayList.size() - 1; i4++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i4));
                    }
                    return pm.X2(rf6.a0(null, null, z ? 2131746647 : 2131746644, stringBuffer, c50.g(1, arrayList)));
                }
                if (o3h.a(i, 1)) {
                    jfc jfcVar = facVar.fwd_from;
                    return pm.X2(rf6.a0(null, null, 2131746649, nth.t(gg7.w1(i2).O0(Long.valueOf(-(jfcVar != null ? nth.n(jfcVar.from_id) : z77.E0(z77Var.k)))))));
                }
                if (o3h.a(i, 2)) {
                    return pm.X2(rf6.M0(2131746646, null));
                }
            }
        }
        return null;
    }
}
