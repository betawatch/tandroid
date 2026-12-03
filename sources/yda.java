// default package

import java.util.Iterator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
