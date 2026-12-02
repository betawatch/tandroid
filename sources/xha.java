// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xha extends zha {
    public final /* synthetic */ byte f;
    public final /* synthetic */ wha g;
    public final /* synthetic */ aia h;

    public /* synthetic */ xha(aia aiaVar, wha whaVar, byte b) {
        this.f = b;
        this.h = aiaVar;
        this.g = whaVar;
    }

    @Override // zha
    public final void a() {
        byte b = this.f;
        aia aiaVar = this.h;
        switch (b) {
            case 0:
                rha rhaVar = aiaVar.h;
                float f = rhaVar.i;
                float f2 = rhaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                rha rhaVar2 = aiaVar.h;
                float f3 = rhaVar2.d;
                float f4 = rhaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // zha
    public final void b(float f, float f2) {
        byte b = this.f;
        wha whaVar = this.g;
        aia aiaVar = this.h;
        switch (b) {
            case 0:
                rha rhaVar = aiaVar.h;
                rhaVar.i = f;
                rhaVar.j = f2;
                this.d = f;
                this.e = f2;
                whaVar.a();
                break;
            default:
                rha rhaVar2 = aiaVar.h;
                rhaVar2.d = f;
                rhaVar2.e = f2;
                this.d = f;
                this.e = f2;
                whaVar.a();
                break;
        }
    }
}
