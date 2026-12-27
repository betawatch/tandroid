// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vpa implements mpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vpa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mpa
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qpa qpaVar = new qpa();
                qpaVar.c = ((h86) obj).create(qpaVar, qpaVar);
                return qpaVar;
            default:
                return (Iterator) obj;
        }
    }
}
