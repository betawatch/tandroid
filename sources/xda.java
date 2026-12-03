// default package

import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xda implements rda {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xda(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rda
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sda sdaVar = new sda();
                sdaVar.c = ((kz5) obj).create(sdaVar, sdaVar);
                return sdaVar;
            default:
                return (Iterator) obj;
        }
    }
}
