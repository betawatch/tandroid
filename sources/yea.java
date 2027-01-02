// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yea implements te, fg7 {
    public final /* synthetic */ yga a;
    public final /* synthetic */ i0d b;

    public /* synthetic */ yea(yga ygaVar, i0d i0dVar) {
        this.a = ygaVar;
        this.b = i0dVar;
    }

    @Override // fg7
    public final void a(String str) {
        this.a.F0(this.b, str);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        yga ygaVar = this.a;
        e eVar = ygaVar.k1;
        eVar.getMessagesController().S1().r(arrayList, ygaVar.c1);
        d41.b0(eVar).Q(R.raw.ic_delete, 36, md6.G(1, "StoriesDeleted", new Object[0])).j();
        ygaVar.E(false);
    }
}
