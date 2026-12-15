// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vw5 implements v59, zaa {
    public final Object a;

    public /* synthetic */ vw5(Object obj) {
        this.a = obj;
    }

    public static vw5 a(Object obj) {
        if (obj != null) {
            return new vw5(obj);
        }
        oad.f("instance cannot be null");
        return null;
    }

    @Override // w59
    public final Object get() {
        return this.a;
    }
}
