// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y8c implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g9c b;

    public /* synthetic */ y8c(g9c g9cVar, byte b) {
        this.a = b;
        this.b = g9cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g9c g9cVar = this.b;
        switch (b) {
            case 0:
                g9cVar.dismiss();
                break;
            case 1:
                g9cVar.dismiss();
                break;
            case 2:
                g9cVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = g9cVar.T1;
                if (charSequence != null) {
                    g9cVar.U1.a(charSequence);
                }
                g9cVar.dismiss();
                break;
            default:
                final g9c g9cVar2 = this.b;
                hx5 I = hx5.I(g9cVar2.c, g9cVar2.H0, view);
                I.i0 = gl.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.j0 = true;
                ScrollView scrollView = new ScrollView(g9cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(g9cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < g9cVar2.Y1.length) {
                    g9cVar2.T0(I, linearLayout, g9cVar2.X1 == i2, g9cVar2.Z1[i2], new xh7(g9cVar2, i2, (byte) 23));
                    i2++;
                }
                View j8Var = new j8(g9cVar2.getContext(), g9cVar2.H0);
                j8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var, vxe.o(-1, 8));
                ArrayList n = gac.n(null);
                ArrayList m = gac.m();
                if (!TextUtils.isEmpty(g9cVar2.W1)) {
                    g9cVar2.T0(I, linearLayout, true, w8c.z0(w8c.E0(g9cVar2.W1, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final z9c z9cVar = (z9c) n.get(i3);
                    if (!TextUtils.equals(z9cVar.a, g9cVar2.W1)) {
                        String str = z9cVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        g9cVar2.T0(I, linearLayout, false, str, new Runnable() { // from class: x8c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                z9c z9cVar2 = z9cVar;
                                g9c g9cVar3 = g9cVar2;
                                switch (b3) {
                                    case 0:
                                        g9cVar3.U0();
                                        String str2 = z9cVar2.a;
                                        g9cVar3.W1 = str2;
                                        w8c.J0(str2);
                                        g9cVar3.V0();
                                        break;
                                    default:
                                        g9cVar3.U0();
                                        String str3 = z9cVar2.a;
                                        g9cVar3.W1 = str3;
                                        w8c.J0(str3);
                                        g9cVar3.V0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(g9cVar2.getContext(), g9cVar2.H0);
                j8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var2, vxe.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final z9c z9cVar2 = (z9c) obj;
                    g9cVar2.T0(I, linearLayout, TextUtils.equals(z9cVar2.a, g9cVar2.W1), z9cVar2.b, new Runnable() { // from class: x8c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            z9c z9cVar22 = z9cVar2;
                            g9c g9cVar3 = g9cVar2;
                            switch (b3) {
                                case 0:
                                    g9cVar3.U0();
                                    String str2 = z9cVar22.a;
                                    g9cVar3.W1 = str2;
                                    w8c.J0(str2);
                                    g9cVar3.V0();
                                    break;
                                default:
                                    g9cVar3.U0();
                                    String str3 = z9cVar22.a;
                                    g9cVar3.W1 = str3;
                                    w8c.J0(str3);
                                    g9cVar3.V0();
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
