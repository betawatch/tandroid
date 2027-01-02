// default package

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Serializable h;
    public final /* synthetic */ r2c n;
    public final /* synthetic */ int[] r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ uo1 w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vo1(ku1 ku1Var, int i, ArrayList arrayList, String[] strArr, String str, String str2, r2c r2cVar, int[] iArr, CharSequence charSequence, boolean z, uo1 uo1Var) {
        this.a = (byte) 2;
        this.b = ku1Var;
        this.c = i;
        this.d = arrayList;
        this.h = strArr;
        this.e = str;
        this.f = str2;
        this.n = r2cVar;
        this.r = iArr;
        this.x = charSequence;
        this.s = z;
        this.w = uo1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.x;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                this.b.F8(this.c, this.d, this.e, this.f, (String) obj2, this.n, this.r, (prc) obj, this.s, this.w);
                break;
            case 1:
                this.b.G8(this.c, this.d, this.e, this.f, (String) obj2, this.n, this.r, (CharSequence) obj, this.s, this.w);
                break;
            default:
                boolean z = this.s;
                uo1 uo1Var = this.w;
                this.b.H8(this.c, this.d, (String[]) obj2, this.e, this.f, this.n, this.r, (CharSequence) obj, z, uo1Var);
                break;
        }
    }

    public /* synthetic */ vo1(ku1 ku1Var, int i, ArrayList arrayList, String str, String str2, String str3, r2c r2cVar, int[] iArr, Object obj, boolean z, uo1 uo1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = i;
        this.d = arrayList;
        this.e = str;
        this.f = str2;
        this.h = str3;
        this.n = r2cVar;
        this.r = iArr;
        this.x = obj;
        this.s = z;
        this.w = uo1Var;
    }
}
