// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wd6 {
    public final Object a;
    public w41 b = new w41();
    public boolean c;
    public boolean d;

    public wd6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wd6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((wd6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
