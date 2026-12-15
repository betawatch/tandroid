// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zdc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hec b;

    public /* synthetic */ zdc(hec hecVar, byte b) {
        this.a = b;
        this.b = hecVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hec hecVar = this.b;
        switch (b) {
            case 0:
                hecVar.dismiss();
                break;
            case 1:
                hecVar.dismiss();
                break;
            case 2:
                hecVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = hecVar.T1;
                if (charSequence != null) {
                    hecVar.U1.a(charSequence);
                }
                hecVar.dismiss();
                break;
            default:
                final hec hecVar2 = this.b;
                s06 I = s06.I(hecVar2.c, hecVar2.H0, view);
                I.p0 = bm.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(hecVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(hecVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < hecVar2.Y1.length) {
                    hecVar2.T0(I, linearLayout, hecVar2.X1 == i2, hecVar2.Z1[i2], new ji7(hecVar2, i2, (byte) 29));
                    i2++;
                }
                View l8Var = new l8(hecVar2.getContext(), hecVar2.H0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, h3f.o(-1, 8));
                ArrayList o = hfc.o(null);
                ArrayList n = hfc.n();
                if (!TextUtils.isEmpty(hecVar2.W1)) {
                    hecVar2.T0(I, linearLayout, true, xdc.A0(xdc.F0(hecVar2.W1, null, null, false)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final zec zecVar = (zec) o.get(i3);
                    if (!TextUtils.equals(zecVar.a, hecVar2.W1)) {
                        String str = zecVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        hecVar2.T0(I, linearLayout, false, str, new Runnable() { // from class: ydc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                zec zecVar2 = zecVar;
                                hec hecVar3 = hecVar2;
                                switch (b3) {
                                    case 0:
                                        hecVar3.U0();
                                        String str2 = zecVar2.a;
                                        hecVar3.W1 = str2;
                                        xdc.K0(str2);
                                        hecVar3.V0();
                                        break;
                                    default:
                                        hecVar3.U0();
                                        String str3 = zecVar2.a;
                                        hecVar3.W1 = str3;
                                        xdc.K0(str3);
                                        hecVar3.V0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(hecVar2.getContext(), hecVar2.H0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, h3f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final zec zecVar2 = (zec) obj;
                    hecVar2.T0(I, linearLayout, TextUtils.equals(zecVar2.a, hecVar2.W1), zecVar2.b, new Runnable() { // from class: ydc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            zec zecVar22 = zecVar2;
                            hec hecVar3 = hecVar2;
                            switch (b3) {
                                case 0:
                                    hecVar3.U0();
                                    String str2 = zecVar22.a;
                                    hecVar3.W1 = str2;
                                    xdc.K0(str2);
                                    hecVar3.V0();
                                    break;
                                default:
                                    hecVar3.U0();
                                    String str3 = zecVar22.a;
                                    hecVar3.W1 = str3;
                                    xdc.K0(str3);
                                    hecVar3.V0();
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
