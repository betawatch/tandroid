// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class w8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;
    public final /* synthetic */ jxb c;
    public final /* synthetic */ e d;
    public final /* synthetic */ y8e e;

    public /* synthetic */ w8a(hba hbaVar, jxb jxbVar, e eVar, y8e y8eVar, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = jxbVar;
        this.d = eVar;
        this.e = y8eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y8e y8eVar = this.e;
        e eVar = this.d;
        jxb jxbVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                sk.c0(hbaVar.currentAccount, jxbVar, eVar, y8eVar, new Object[0]);
                break;
            default:
                sk.c0(hbaVar.currentAccount, jxbVar, eVar, y8eVar, new Object[0]);
                break;
        }
    }
}
