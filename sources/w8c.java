// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w8c implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9c b;

    public /* synthetic */ w8c(e9c e9cVar, byte b) {
        this.a = b;
        this.b = e9cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        e9c e9cVar = this.b;
        switch (b) {
            case 0:
                e9cVar.dismiss();
                break;
            case 1:
                e9cVar.dismiss();
                break;
            case 2:
                e9cVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = e9cVar.T1;
                if (charSequence != null) {
                    e9cVar.U1.a(charSequence);
                }
                e9cVar.dismiss();
                break;
            default:
                final e9c e9cVar2 = this.b;
                ix5 I = ix5.I(e9cVar2.c, e9cVar2.H0, view);
                I.i0 = gl.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.j0 = true;
                ScrollView scrollView = new ScrollView(e9cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(e9cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < e9cVar2.Y1.length) {
                    e9cVar2.T0(I, linearLayout, e9cVar2.X1 == i2, e9cVar2.Z1[i2], new zh7(e9cVar2, i2, (byte) 23));
                    i2++;
                }
                View j8Var = new j8(e9cVar2.getContext(), e9cVar2.H0);
                j8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var, uxe.o(-1, 8));
                ArrayList n = dac.n(null);
                ArrayList m = dac.m();
                if (!TextUtils.isEmpty(e9cVar2.W1)) {
                    e9cVar2.T0(I, linearLayout, true, u8c.z0(u8c.E0(e9cVar2.W1, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final w9c w9cVar = (w9c) n.get(i3);
                    if (!TextUtils.equals(w9cVar.a, e9cVar2.W1)) {
                        String str = w9cVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        e9cVar2.T0(I, linearLayout, false, str, new Runnable() { // from class: v8c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                w9c w9cVar2 = w9cVar;
                                e9c e9cVar3 = e9cVar2;
                                switch (b3) {
                                    case 0:
                                        e9cVar3.U0();
                                        String str2 = w9cVar2.a;
                                        e9cVar3.W1 = str2;
                                        u8c.J0(str2);
                                        e9cVar3.V0();
                                        break;
                                    default:
                                        e9cVar3.U0();
                                        String str3 = w9cVar2.a;
                                        e9cVar3.W1 = str3;
                                        u8c.J0(str3);
                                        e9cVar3.V0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(e9cVar2.getContext(), e9cVar2.H0);
                j8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var2, uxe.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final w9c w9cVar2 = (w9c) obj;
                    e9cVar2.T0(I, linearLayout, TextUtils.equals(w9cVar2.a, e9cVar2.W1), w9cVar2.b, new Runnable() { // from class: v8c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            w9c w9cVar22 = w9cVar2;
                            e9c e9cVar3 = e9cVar2;
                            switch (b3) {
                                case 0:
                                    e9cVar3.U0();
                                    String str2 = w9cVar22.a;
                                    e9cVar3.W1 = str2;
                                    u8c.J0(str2);
                                    e9cVar3.V0();
                                    break;
                                default:
                                    e9cVar3.U0();
                                    String str3 = w9cVar22.a;
                                    e9cVar3.W1 = str3;
                                    u8c.J0(str3);
                                    e9cVar3.V0();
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
