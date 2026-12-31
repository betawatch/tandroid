// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class vjc extends TLObject {
    public int flags;
    public File local;
    public boolean part;
    public boolean rtl;
    public String url;
    public boolean v2;
    public int views;
    public boolean web;
    public ArrayList<wjc> blocks = new ArrayList<>();
    public ArrayList<TLRPC.Photo> photos = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static vjc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        mmc tL_pagePart_layer67;
        switch (i) {
            case TL_iv.TL_pagePart_layer67.constructor /* -1913754556 */:
                tL_pagePart_layer67 = new TL_iv.TL_pagePart_layer67();
                break;
            case TL_iv.TL_pagePart_layer82.constructor /* -1908433218 */:
                tL_pagePart_layer67 = new TL_iv.TL_pagePart_layer82();
                break;
            case mmc.constructor /* -1738178803 */:
                tL_pagePart_layer67 = new mmc();
                break;
            case -1366746132:
                tL_pagePart_layer67 = new nmc();
                break;
            case TL_iv.TL_pageFull_layer67.constructor /* -677274263 */:
                tL_pagePart_layer67 = new TL_iv.TL_pageFull_layer67();
                break;
            case -241590104:
                tL_pagePart_layer67 = new omc();
                tL_pagePart_layer67.url = "";
                break;
            case TL_iv.TL_pageFull_layer82.constructor /* 1433323434 */:
                tL_pagePart_layer67 = new TL_iv.TL_pageFull_layer82();
                break;
            default:
                tL_pagePart_layer67 = null;
                break;
        }
        return (vjc) TLObject.TLdeserialize("Page", tL_pagePart_layer67, inputSerializedData, i, z);
    }
}
