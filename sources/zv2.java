// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zv2 extends LinearLayout {
    public final vf0 a;
    public final nka b;
    public final ave c;
    public vzc d;

    public zv2(Context context, ave aveVar) {
        super(context);
        this.c = aveVar;
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        nka nkaVar = new nka(context);
        this.b = nkaVar;
        nkaVar.setTextSize(16);
        nkaVar.setTextColor(-1);
        setOrientation(0);
        addView(vf0Var, f2i.t(24, 24, 17, 17, 0, 17, 0));
        addView(nkaVar, f2i.t(-2, -2, 17, 0, 0, 12, 0));
    }
}
