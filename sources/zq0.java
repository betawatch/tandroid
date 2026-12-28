// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zq0 extends jf9 {
    public final /* synthetic */ byte c;
    public Object d;
    public Object e;
    public Object f;

    public zq0(t32 t32Var, Context context) {
        this.c = (byte) 2;
        this.f = t32Var;
        this.d = new ArrayList();
        this.e = context;
    }

    @Override // of9
    public final void B(qf9 qf9Var) {
        switch (this.c) {
            case 1:
                ((jf9) this.d).B(new b01(this, qf9Var));
                break;
            default:
                super.B(qf9Var);
                break;
        }
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                return true;
            case 1:
                return ((jf9) this.d).D(kg9Var);
            default:
                return kg9Var.f == 0;
        }
    }

    public final void E(xo6 xo6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) this.e;
        arrayList2.clear();
        ArrayList arrayList3 = (ArrayList) this.f;
        arrayList3.clear();
        for (int i = 0; i < xo6Var.m(); i++) {
            oqb oqbVar = (oqb) xo6Var.n(i);
            for (int i2 = 0; i2 < oqbVar.commands.size(); i2++) {
                lqb lqbVar = oqbVar.commands.get(i2);
                if (lqbVar != null && lqbVar.command != null) {
                    arrayList.add("/" + lqbVar.command);
                    arrayList2.add(lqbVar.description);
                    arrayList3.add(Boolean.valueOf(lqbVar.ephemeral));
                }
            }
        }
        f();
    }

    @Override // of9
    public final int b() {
        switch (this.c) {
            case 0:
                return ((ArrayList) this.d).size();
            case 1:
                return ((jf9) this.d).b() + 1;
            default:
                return ((ArrayList) this.d).size();
        }
    }

    @Override // of9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                d01 d01Var = (d01) this.f;
                if (i == (d01Var.I1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((jf9) this.d).d(i - (!d01Var.I1 ? 1 : 0));
            case 2:
                return 0;
            default:
                return super.d(i);
        }
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        switch (this.c) {
            case 0:
                yq0 yq0Var = (yq0) kg9Var.a;
                String str = (String) ((ArrayList) this.d).get(i);
                if (((Boolean) ((ArrayList) this.f).get(i)).booleanValue()) {
                    so2 so2Var = new so2(R.drawable.mini_ephemeral_hidden_14, 0);
                    so2Var.a(aje.u6);
                    so2Var.n = 1;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) " *");
                    spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    yq0Var.a.setText(spannableStringBuilder);
                } else {
                    yq0Var.a.setText(str);
                }
                yq0Var.b.setText((CharSequence) ((ArrayList) this.e).get(i));
                yq0Var.c = str;
                break;
            case 1:
                d01 d01Var = (d01) this.f;
                if (i != (d01Var.I1 ? b() - 1 : 0)) {
                    ((jf9) this.d).t(kg9Var, i - (!d01Var.I1 ? 1 : 0));
                    break;
                }
                break;
            default:
                usf usfVar = (usf) kg9Var.a;
                usfVar.d(1, false, false);
                usfVar.setSize(((t32) this.f).N);
                usfVar.e(((ArrayList) this.d).get(i), 1, 0, null);
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                Context context = viewGroup.getContext();
                yq0 yq0Var = new yq0(context);
                yq0Var.setOrientation(0);
                yq0Var.setPadding(nm.M(16.0f), nm.M(8.0f), nm.M(16.0f), nm.M(8.0f));
                yb ybVar = new yb(context, (byte) 17);
                yq0Var.b = ybVar;
                yv7.i(ybVar);
                ybVar.setTextSize(1, 16.0f);
                int i2 = aje.A6;
                cke.X(ybVar, i2, null);
                ybVar.setTag(Integer.valueOf(i2));
                ybVar.setMaxLines(2);
                ybVar.setEllipsize(TextUtils.TruncateAt.END);
                yq0Var.addView(ybVar, nqh.q(-1, -2, 1.0f, 16, 0, 0, nm.M(8.0f), 0));
                TextView textView = new TextView(context);
                yq0Var.a = textView;
                textView.setTextSize(1, 14.0f);
                int i3 = aje.s6;
                cke.X(textView, i3, null);
                textView.setTag(Integer.valueOf(i3));
                yq0Var.addView(textView, nqh.p(-2, -2, 0.0f, 16));
                yq0Var.setLayoutParams(new wf9(-1, -2));
                return new ue9(yq0Var);
            case 1:
                return i == -1000 ? new ue9(new ub((d01) this.f, (Context) this.e)) : ((jf9) this.d).x(viewGroup, i);
            default:
                s32 s32Var = new s32(this, (Context) this.e);
                s32Var.b = false;
                return new ue9(s32Var);
        }
    }

    public zq0(d01 d01Var, jf9 jf9Var, Context context) {
        this.c = (byte) 1;
        this.f = d01Var;
        this.d = jf9Var;
        this.e = context;
    }
}
