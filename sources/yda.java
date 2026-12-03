// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
