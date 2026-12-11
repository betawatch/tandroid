// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vkf {
    public Object a;
    public vrf b;
    public stf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        vrf vrfVar = this.b;
        if (vrfVar != null) {
            hqf hqfVar = vrfVar.b;
            hqfVar.getClass();
            if (obj == null) {
                obj = mif.h;
            }
            if (mif.f.d(hqfVar, null, obj)) {
                mif.d(hqfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        stf stfVar;
        vrf vrfVar = this.b;
        if (vrfVar != null) {
            hqf hqfVar = vrfVar.b;
            if (!hqfVar.isDone()) {
                if (mif.f.d(hqfVar, null, new oje(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    mif.d(hqfVar);
                }
            }
        }
        if (this.d || (stfVar = this.c) == null) {
            return;
        }
        stfVar.i(null);
    }
}
