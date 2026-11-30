// default package

import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class w73 extends IOException {
    public final int a;

    public w73(int i) {
        this.a = i;
    }

    public w73(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public w73(String str, int i) {
        super(str);
        this.a = i;
    }

    public w73(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
