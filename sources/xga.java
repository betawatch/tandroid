// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xga {
    public final int a;
    public final int b;
    public final vfa c;
    public final /* synthetic */ yga d;

    public xga(yga ygaVar, Context context, int i) {
        this.d = ygaVar;
        this.b = i;
        int i2 = ygaVar.d2;
        ygaVar.d2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new vfa(this, context, i);
    }
}
