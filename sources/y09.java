// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y09 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ xjf c;
    public final /* synthetic */ e d;

    public /* synthetic */ y09(String str, xjf xjfVar, e eVar) {
        this.b = str;
        this.c = xjfVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        xjf xjfVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                a19.p(eVar, 0, new y09(str, xjfVar, eVar));
                break;
            default:
                if (str == null) {
                    d41.b0(eVar).O(md6.M0(2131745390, null), md6.M0(2131751028, null)).j();
                    break;
                } else {
                    xjfVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ y09(e eVar, String str, xjf xjfVar) {
        this.d = eVar;
        this.b = str;
        this.c = xjfVar;
    }
}
