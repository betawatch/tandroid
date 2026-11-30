// default package

import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yaa implements saa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yaa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // saa
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                taa taaVar = new taa();
                taaVar.c = ((pw5) obj).create(taaVar, taaVar);
                return taaVar;
            default:
                return (Iterator) obj;
        }
    }
}
