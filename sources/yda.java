// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yda implements sda {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yda(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sda
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tda tdaVar = new tda();
                tdaVar.c = ((mz5) obj).create(tdaVar, tdaVar);
                return tdaVar;
            default:
                return (Iterator) obj;
        }
    }
}
