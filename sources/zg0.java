// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bqd b;
    public final /* synthetic */ Context c;

    public /* synthetic */ zg0(qq3 qq3Var, bqd bqdVar, Context context) {
        this.a = (byte) 1;
        this.b = bqdVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bqd bqdVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new nhb(context, bqdVar).show();
                break;
            case 1:
                df[] dfVarArr = new df[1];
                SpannableStringBuilder V2 = an.V2(an.M2(oo6.M0(2131754128, null), bqdVar, new pk0(dfVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(V2);
                while (matcher.find()) {
                    V2.setSpan(new nm(dfVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
                String M0 = oo6.M0(2131754127, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = V2;
                alertDialog$Builder.j(oo6.M0(2131754129, null), null);
                dfVarArr[0] = alertDialog$Builder.o();
                break;
            default:
                bwe.X0(context, bqdVar);
                break;
        }
    }

    public /* synthetic */ zg0(Context context, bqd bqdVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = bqdVar;
    }
}
