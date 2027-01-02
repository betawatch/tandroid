// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ave b;
    public final /* synthetic */ Context c;

    public /* synthetic */ zf0(vk3 vk3Var, ave aveVar, Context context) {
        this.a = (byte) 1;
        this.b = aveVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ave aveVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new exa(context, aveVar).show();
                break;
            case 1:
                bf[] bfVarArr = new bf[1];
                SpannableStringBuilder V2 = pm.V2(pm.M2(md6.M0(2131754128, null), aveVar, new pj0(bfVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(V2);
                while (matcher.find()) {
                    V2.setSpan(new cm(bfVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                String M0 = md6.M0(2131754127, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = V2;
                alertDialog$Builder.j(md6.M0(2131754129, null), null);
                bfVarArr[0] = alertDialog$Builder.o();
                break;
            default:
                szf.X0(context, aveVar);
                break;
        }
    }

    public /* synthetic */ zf0(Context context, ave aveVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = aveVar;
    }
}
