// default package

import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                tdaVar.c = ((lz5) obj).create(tdaVar, tdaVar);
                return tdaVar;
            default:
                return (Iterator) obj;
        }
    }
}
