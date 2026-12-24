// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xoc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gpc b;

    public /* synthetic */ xoc(gpc gpcVar, byte b) {
        this.a = b;
        this.b = gpcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gpc gpcVar = this.b;
        switch (b) {
            case 0:
                gpcVar.dismiss();
                break;
            case 1:
                gpcVar.dismiss();
                break;
            case 2:
                gpcVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = gpcVar.W1;
                if (charSequence != null) {
                    gpcVar.X1.a(charSequence);
                }
                gpcVar.dismiss();
                break;
            default:
                final gpc gpcVar2 = this.b;
                g76 I = g76.I(gpcVar2.c, gpcVar2.K0, view);
                I.p0 = cn.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(gpcVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(gpcVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < gpcVar2.b2.length) {
                    gpcVar2.U0(I, linearLayout, gpcVar2.a2 == i2, gpcVar2.c2[i2], new ds7(gpcVar2, i2, (byte) 29));
                    i2++;
                }
                View l8Var = new l8(gpcVar2.getContext(), gpcVar2.K0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, mgf.o(-1, 8));
                ArrayList o = hqc.o(null);
                ArrayList n = hqc.n();
                if (!TextUtils.isEmpty(gpcVar2.Z1)) {
                    gpcVar2.U0(I, linearLayout, true, voc.B0(voc.G0(gpcVar2.Z1, null, null)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final zpc zpcVar = (zpc) o.get(i3);
                    if (!TextUtils.equals(zpcVar.a, gpcVar2.Z1)) {
                        String str = zpcVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        gpcVar2.U0(I, linearLayout, false, str, new Runnable() { // from class: woc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                zpc zpcVar2 = zpcVar;
                                gpc gpcVar3 = gpcVar2;
                                switch (b3) {
                                    case 0:
                                        gpcVar3.V0();
                                        String str2 = zpcVar2.a;
                                        gpcVar3.Z1 = str2;
                                        voc.L0(str2);
                                        gpcVar3.W0();
                                        break;
                                    default:
                                        gpcVar3.V0();
                                        String str3 = zpcVar2.a;
                                        gpcVar3.Z1 = str3;
                                        voc.L0(str3);
                                        gpcVar3.W0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(gpcVar2.getContext(), gpcVar2.K0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, mgf.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final zpc zpcVar2 = (zpc) obj;
                    gpcVar2.U0(I, linearLayout, TextUtils.equals(zpcVar2.a, gpcVar2.Z1), zpcVar2.b, new Runnable() { // from class: woc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            zpc zpcVar22 = zpcVar2;
                            gpc gpcVar3 = gpcVar2;
                            switch (b3) {
                                case 0:
                                    gpcVar3.V0();
                                    String str2 = zpcVar22.a;
                                    gpcVar3.Z1 = str2;
                                    voc.L0(str2);
                                    gpcVar3.W0();
                                    break;
                                default:
                                    gpcVar3.V0();
                                    String str3 = zpcVar22.a;
                                    gpcVar3.Z1 = str3;
                                    voc.L0(str3);
                                    gpcVar3.W0();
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
