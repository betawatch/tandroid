// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn1 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yn1(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[LOOP:1: B:19:0x0082->B:21:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        wue wueVar;
        SpannableStringBuilder spannableStringBuilder;
        int size;
        int i;
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((wu1) obj2).ea(this.b, this.c, (Long) obj);
                break;
            case 1:
                dr1 dr1Var = (dr1) obj2;
                Long l = (Long) obj;
                wu1 wu1Var = dr1Var.b;
                if (wu1Var.getParentActivity() != null) {
                    Activity parentActivity = wu1Var.getParentActivity();
                    String M0 = rf6.M0(2131745822, null);
                    int i2 = gd2.p0(wu1Var.e) ? 2131745826 : 2131745827;
                    long j = this.b;
                    SpannableStringBuilder X2 = pm.X2(rf6.a0(null, null, i2, nth.s(j)));
                    String H = l.longValue() > 0 ? rf6.H(',', "RemoveMessageFeeRefund", (int) l.longValue()) : null;
                    String M02 = rf6.M0(2131751740, null);
                    no1 no1Var = new no1(dr1Var, j, this.c, l, (byte) 1);
                    wueVar = ((e) wu1Var).resourceProvider;
                    sk.f0(parentActivity, M0, X2, H, M02, no1Var, wueVar, true);
                    break;
                }
                break;
            default:
                axa axaVar = (axa) obj2;
                ArrayList arrayList = (ArrayList) obj;
                on onVar = axaVar.I;
                if (this.b == this.c) {
                    axaVar.h0 = arrayList;
                    onVar.animate().alpha(axaVar.s ? 0.0f : axaVar.h0 != null ? 1.0f : 0.25f).setInterpolator(t43.h).setDuration(420L).start();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if ((arrayList.get(i3) instanceof vwc) && !(((hwc) arrayList.get(i3)).rarity instanceof owc)) {
                            arrayList2.add((vwc) arrayList.get(i3));
                            if (arrayList2.size() >= 3) {
                                spannableStringBuilder = new SpannableStringBuilder();
                                size = arrayList2.size();
                                i = 0;
                                while (i < size) {
                                    Object obj3 = arrayList2.get(i);
                                    i++;
                                    spannableStringBuilder.append((CharSequence) "x");
                                    spannableStringBuilder.setSpan(new pn(((vwc) obj3).document, onVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                                spannableStringBuilder.append((CharSequence) pm.J2(rf6.M0(2131749617, null), false, pm.M(1.0f), pm.M(1.0f)));
                                onVar.setText(spannableStringBuilder);
                                break;
                            }
                        }
                    }
                    spannableStringBuilder = new SpannableStringBuilder();
                    size = arrayList2.size();
                    i = 0;
                    while (i < size) {
                    }
                    if (spannableStringBuilder.length() > 0) {
                    }
                    spannableStringBuilder.append((CharSequence) pm.J2(rf6.M0(2131749617, null), false, pm.M(1.0f), pm.M(1.0f)));
                    onVar.setText(spannableStringBuilder);
                }
                break;
        }
    }
}
