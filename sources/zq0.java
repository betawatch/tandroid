// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zq0 extends bh9 {
    public final /* synthetic */ byte c;
    public Object d;
    public Object e;
    public Object f;

    public zq0(u32 u32Var, Context context) {
        this.c = (byte) 2;
        this.f = u32Var;
        this.d = new ArrayList();
        this.e = context;
    }

    @Override // gh9
    public final void B(ih9 ih9Var) {
        switch (this.c) {
            case 1:
                ((bh9) this.d).B(new b01(this, ih9Var));
                break;
            default:
                super.B(ih9Var);
                break;
        }
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                return true;
            case 1:
                return ((bh9) this.d).D(ci9Var);
            default:
                return ci9Var.f == 0;
        }
    }

    public final void E(sp6 sp6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) this.e;
        arrayList2.clear();
        ArrayList arrayList3 = (ArrayList) this.f;
        arrayList3.clear();
        for (int i = 0; i < sp6Var.m(); i++) {
            wsb wsbVar = (wsb) sp6Var.n(i);
            for (int i2 = 0; i2 < wsbVar.commands.size(); i2++) {
                tsb tsbVar = wsbVar.commands.get(i2);
                if (tsbVar != null && tsbVar.command != null) {
                    arrayList.add("/" + tsbVar.command);
                    arrayList2.add(tsbVar.description);
                    arrayList3.add(Boolean.valueOf(tsbVar.ephemeral));
                }
            }
        }
        f();
    }

    @Override // gh9
    public final int b() {
        switch (this.c) {
            case 0:
                return ((ArrayList) this.d).size();
            case 1:
                return ((bh9) this.d).b() + 1;
            default:
                return ((ArrayList) this.d).size();
        }
    }

    @Override // gh9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                d01 d01Var = (d01) this.f;
                if (i == (d01Var.I1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((bh9) this.d).d(i - (!d01Var.I1 ? 1 : 0));
            case 2:
                return 0;
            default:
                return super.d(i);
        }
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        switch (this.c) {
            case 0:
                yq0 yq0Var = (yq0) ci9Var.a;
                String str = (String) ((ArrayList) this.d).get(i);
                if (((Boolean) ((ArrayList) this.f).get(i)).booleanValue()) {
                    to2 to2Var = new to2(R.drawable.mini_ephemeral_hidden_14, 0);
                    to2Var.a(yle.u6);
                    to2Var.n = 1;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) " *");
                    spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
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
                    ((bh9) this.d).t(ci9Var, i - (!d01Var.I1 ? 1 : 0));
                    break;
                }
                break;
            default:
                owf owfVar = (owf) ci9Var.a;
                owfVar.d(1, false, false);
                owfVar.setSize(((u32) this.f).N);
                owfVar.e(((ArrayList) this.d).get(i), 1, 0, null);
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                Context context = viewGroup.getContext();
                yq0 yq0Var = new yq0(context);
                yq0Var.setOrientation(0);
                yq0Var.setPadding(nm.M(16.0f), nm.M(8.0f), nm.M(16.0f), nm.M(8.0f));
                yb ybVar = new yb(context, (byte) 17);
                yq0Var.b = ybVar;
                ex7.i(ybVar);
                ybVar.setTextSize(1, 16.0f);
                int i2 = yle.A6;
                ane.X(ybVar, i2, null);
                ybVar.setTag(Integer.valueOf(i2));
                ybVar.setMaxLines(2);
                ybVar.setEllipsize(TextUtils.TruncateAt.END);
                yq0Var.addView(ybVar, euh.q(-1, -2, 1.0f, 16, 0, 0, nm.M(8.0f), 0));
                TextView textView = new TextView(context);
                yq0Var.a = textView;
                textView.setTextSize(1, 14.0f);
                int i3 = yle.s6;
                ane.X(textView, i3, null);
                textView.setTag(Integer.valueOf(i3));
                yq0Var.addView(textView, euh.p(-2, -2, 0.0f, 16));
                yq0Var.setLayoutParams(new oh9(-1, -2));
                return new mg9(yq0Var);
            case 1:
                return i == -1000 ? new mg9(new ub((d01) this.f, (Context) this.e)) : ((bh9) this.d).x(viewGroup, i);
            default:
                t32 t32Var = new t32(this, (Context) this.e);
                t32Var.b = false;
                return new mg9(t32Var);
        }
    }

    public zq0(d01 d01Var, bh9 bh9Var, Context context) {
        this.c = (byte) 1;
        this.f = d01Var;
        this.d = bh9Var;
        this.e = context;
    }
}
