// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zbc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hcc b;

    public /* synthetic */ zbc(hcc hccVar, byte b) {
        this.a = b;
        this.b = hccVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hcc hccVar = this.b;
        switch (b) {
            case 0:
                hccVar.dismiss();
                break;
            case 1:
                hccVar.dismiss();
                break;
            case 2:
                hccVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = hccVar.T1;
                if (charSequence != null) {
                    hccVar.U1.a(charSequence);
                }
                hccVar.dismiss();
                break;
            default:
                final hcc hccVar2 = this.b;
                uz5 I = uz5.I(hccVar2.c, hccVar2.H0, view);
                I.p0 = am.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(hccVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(hccVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < hccVar2.Y1.length) {
                    hccVar2.T0(I, linearLayout, hccVar2.X1 == i2, hccVar2.Z1[i2], new jh7(hccVar2, i2, (byte) 29));
                    i2++;
                }
                View l8Var = new l8(hccVar2.getContext(), hccVar2.H0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, b1f.o(-1, 8));
                ArrayList o = hdc.o(null);
                ArrayList n = hdc.n();
                if (!TextUtils.isEmpty(hccVar2.W1)) {
                    hccVar2.T0(I, linearLayout, true, xbc.A0(xbc.F0(hccVar2.W1, null, null, false)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final zcc zccVar = (zcc) o.get(i3);
                    if (!TextUtils.equals(zccVar.a, hccVar2.W1)) {
                        String str = zccVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        hccVar2.T0(I, linearLayout, false, str, new Runnable() { // from class: ybc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                zcc zccVar2 = zccVar;
                                hcc hccVar3 = hccVar2;
                                switch (b3) {
                                    case 0:
                                        hccVar3.U0();
                                        String str2 = zccVar2.a;
                                        hccVar3.W1 = str2;
                                        xbc.K0(str2);
                                        hccVar3.V0();
                                        break;
                                    default:
                                        hccVar3.U0();
                                        String str3 = zccVar2.a;
                                        hccVar3.W1 = str3;
                                        xbc.K0(str3);
                                        hccVar3.V0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(hccVar2.getContext(), hccVar2.H0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, b1f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final zcc zccVar2 = (zcc) obj;
                    hccVar2.T0(I, linearLayout, TextUtils.equals(zccVar2.a, hccVar2.W1), zccVar2.b, new Runnable() { // from class: ybc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            zcc zccVar22 = zccVar2;
                            hcc hccVar3 = hccVar2;
                            switch (b3) {
                                case 0:
                                    hccVar3.U0();
                                    String str2 = zccVar22.a;
                                    hccVar3.W1 = str2;
                                    xbc.K0(str2);
                                    hccVar3.V0();
                                    break;
                                default:
                                    hccVar3.U0();
                                    String str3 = zccVar22.a;
                                    hccVar3.W1 = str3;
                                    xbc.K0(str3);
                                    hccVar3.V0();
                                    break;
                            }
                        }
                    });
                }
                I.c0();
                break;
        }
    }
}
