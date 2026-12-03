// default package

import android.app.DownloadManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebView;
import java.net.URLDecoder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class xv0 implements View.OnLongClickListener {
    public final /* synthetic */ lw0 a;

    public xv0(lw0 lw0Var) {
        this.a = lw0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        final byte b = 0;
        final byte b2 = 1;
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            pl.e3(new Runnable(this) { // from class: vv0
                public final /* synthetic */ xv0 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Can't wrap try/catch for region: R(8:22|23|24|(4:28|30|31|32)|37|30|31|32) */
                /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
                
                    r4 = e;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    String str;
                    String str2;
                    Uri parse;
                    String str3;
                    String str4;
                    byte b3 = b;
                    final String str5 = extra;
                    final xv0 xv0Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            lw0 lw0Var = xv0Var.a;
                            ly0 g = ep9.g(1, null, lw0Var.getContext(), false);
                            try {
                                parse = Uri.parse(str5);
                            } catch (Exception e) {
                                try {
                                    ve4.g(e, false);
                                } catch (Exception e2) {
                                    e = e2;
                                    str = str5;
                                    ve4.g(e, true);
                                    str2 = str;
                                    g.Q = true;
                                    g.O = str2;
                                    g.P = false;
                                    CharSequence[] charSequenceArr = {qf6.M0(2131747506, null), qf6.M0(2131747508, null), qf6.M0(2131751724, null)};
                                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: wv0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b5;
                                            String str6 = str5;
                                            xv0 xv0Var2 = xv0Var;
                                            switch (b6) {
                                                case 0:
                                                    lw0 lw0Var2 = xv0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                pl.g(str6);
                                                                pw0 pw0Var = lw0Var2.R;
                                                                if (pw0Var != null) {
                                                                    new c41(pw0Var, pw0Var.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                                if (guessFileName == null) {
                                                                    guessFileName = "image.png";
                                                                }
                                                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                                request.setMimeType("image/*");
                                                                request.setDescription(qf6.M0(2131742469, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) lw0Var2.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                pw0 pw0Var2 = lw0Var2.R;
                                                                if (pw0Var2 != null) {
                                                                    new c41(pw0Var2, pw0Var2.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e3) {
                                                                ve4.g(e3, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", lw0Var2.getContext().getPackageName());
                                                            lw0Var2.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e4) {
                                                            ve4.g(e4, true);
                                                            lw0Var2.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    lw0 lw0Var3 = xv0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                pl.g(str6);
                                                                pw0 pw0Var3 = lw0Var3.R;
                                                                if (pw0Var3 != null) {
                                                                    new c41(pw0Var3, pw0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", lw0Var3.getContext().getPackageName());
                                                                lw0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                ve4.g(e5, true);
                                                                lw0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        lw0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    g.L = charSequenceArr;
                                    g.K = onClickListener;
                                    g.show();
                                    lw0Var.G = g;
                                    return;
                                }
                            }
                            if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                                str = l11.x(parse, null, null, l11.a(parse.getHost()), null);
                                str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                                g.Q = true;
                                g.O = str2;
                                g.P = false;
                                CharSequence[] charSequenceArr2 = {qf6.M0(2131747506, null), qf6.M0(2131747508, null), qf6.M0(2131751724, null)};
                                DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: wv0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        xv0 xv0Var2 = xv0Var;
                                        switch (b6) {
                                            case 0:
                                                lw0 lw0Var2 = xv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pl.g(str6);
                                                            pw0 pw0Var = lw0Var2.R;
                                                            if (pw0Var != null) {
                                                                new c41(pw0Var, pw0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(qf6.M0(2131742469, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) lw0Var2.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            pw0 pw0Var2 = lw0Var2.R;
                                                            if (pw0Var2 != null) {
                                                                new c41(pw0Var2, pw0Var2.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e3) {
                                                            ve4.g(e3, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", lw0Var2.getContext().getPackageName());
                                                        lw0Var2.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e4) {
                                                        ve4.g(e4, true);
                                                        lw0Var2.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                lw0 lw0Var3 = xv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pl.g(str6);
                                                            pw0 pw0Var3 = lw0Var3.R;
                                                            if (pw0Var3 != null) {
                                                                new c41(pw0Var3, pw0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", lw0Var3.getContext().getPackageName());
                                                            lw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e5) {
                                                            ve4.g(e5, true);
                                                            lw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    lw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                g.L = charSequenceArr2;
                                g.K = onClickListener2;
                                g.show();
                                lw0Var.G = g;
                            }
                            str = str5;
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            g.Q = true;
                            g.O = str2;
                            g.P = false;
                            CharSequence[] charSequenceArr22 = {qf6.M0(2131747506, null), qf6.M0(2131747508, null), qf6.M0(2131751724, null)};
                            DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: wv0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    xv0 xv0Var2 = xv0Var;
                                    switch (b6) {
                                        case 0:
                                            lw0 lw0Var2 = xv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pl.g(str6);
                                                        pw0 pw0Var = lw0Var2.R;
                                                        if (pw0Var != null) {
                                                            new c41(pw0Var, pw0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(qf6.M0(2131742469, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) lw0Var2.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        pw0 pw0Var2 = lw0Var2.R;
                                                        if (pw0Var2 != null) {
                                                            new c41(pw0Var2, pw0Var2.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e3) {
                                                        ve4.g(e3, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", lw0Var2.getContext().getPackageName());
                                                    lw0Var2.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e4) {
                                                    ve4.g(e4, true);
                                                    lw0Var2.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            lw0 lw0Var3 = xv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pl.g(str6);
                                                        pw0 pw0Var3 = lw0Var3.R;
                                                        if (pw0Var3 != null) {
                                                            new c41(pw0Var3, pw0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", lw0Var3.getContext().getPackageName());
                                                        lw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e5) {
                                                        ve4.g(e5, true);
                                                        lw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                lw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            g.L = charSequenceArr22;
                            g.K = onClickListener22;
                            g.show();
                            lw0Var.G = g;
                            break;
                        default:
                            lw0 lw0Var2 = xv0Var.a;
                            ly0 g2 = ep9.g(1, null, lw0Var2.getContext(), false);
                            try {
                                Uri parse2 = Uri.parse(str5);
                                str3 = l11.x(parse2, null, null, l11.a(parse2.getHost()), null);
                            } catch (Exception e3) {
                                try {
                                    ve4.g(e3, false);
                                    str3 = str5;
                                } catch (Exception e4) {
                                    e = e4;
                                    str3 = str5;
                                    ve4.g(e, true);
                                    str4 = str3;
                                    g2.Q = true;
                                    g2.O = str4;
                                    g2.P = false;
                                    CharSequence[] charSequenceArr3 = {qf6.M0(2131747508, null), qf6.M0(2131754934, null), qf6.M0(2131751719, null)};
                                    DialogInterface.OnClickListener onClickListener3 = new DialogInterface.OnClickListener() { // from class: wv0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b4;
                                            String str6 = str5;
                                            xv0 xv0Var2 = xv0Var;
                                            switch (b6) {
                                                case 0:
                                                    lw0 lw0Var22 = xv0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                pl.g(str6);
                                                                pw0 pw0Var = lw0Var22.R;
                                                                if (pw0Var != null) {
                                                                    new c41(pw0Var, pw0Var.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                                if (guessFileName == null) {
                                                                    guessFileName = "image.png";
                                                                }
                                                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                                request.setMimeType("image/*");
                                                                request.setDescription(qf6.M0(2131742469, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) lw0Var22.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                pw0 pw0Var2 = lw0Var22.R;
                                                                if (pw0Var2 != null) {
                                                                    new c41(pw0Var2, pw0Var2.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e32) {
                                                                ve4.g(e32, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", lw0Var22.getContext().getPackageName());
                                                            lw0Var22.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e42) {
                                                            ve4.g(e42, true);
                                                            lw0Var22.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    lw0 lw0Var3 = xv0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                pl.g(str6);
                                                                pw0 pw0Var3 = lw0Var3.R;
                                                                if (pw0Var3 != null) {
                                                                    new c41(pw0Var3, pw0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", lw0Var3.getContext().getPackageName());
                                                                lw0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                ve4.g(e5, true);
                                                                lw0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        lw0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    g2.L = charSequenceArr3;
                                    g2.K = onClickListener3;
                                    g2.show();
                                    lw0Var2.G = g2;
                                }
                            }
                            try {
                                str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e5) {
                                e = e5;
                                ve4.g(e, true);
                                str4 = str3;
                                g2.Q = true;
                                g2.O = str4;
                                g2.P = false;
                                CharSequence[] charSequenceArr32 = {qf6.M0(2131747508, null), qf6.M0(2131754934, null), qf6.M0(2131751719, null)};
                                DialogInterface.OnClickListener onClickListener32 = new DialogInterface.OnClickListener() { // from class: wv0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        xv0 xv0Var2 = xv0Var;
                                        switch (b6) {
                                            case 0:
                                                lw0 lw0Var22 = xv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pl.g(str6);
                                                            pw0 pw0Var = lw0Var22.R;
                                                            if (pw0Var != null) {
                                                                new c41(pw0Var, pw0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(qf6.M0(2131742469, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) lw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            pw0 pw0Var2 = lw0Var22.R;
                                                            if (pw0Var2 != null) {
                                                                new c41(pw0Var2, pw0Var2.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            ve4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", lw0Var22.getContext().getPackageName());
                                                        lw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        ve4.g(e42, true);
                                                        lw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                lw0 lw0Var3 = xv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pl.g(str6);
                                                            pw0 pw0Var3 = lw0Var3.R;
                                                            if (pw0Var3 != null) {
                                                                new c41(pw0Var3, pw0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", lw0Var3.getContext().getPackageName());
                                                            lw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            ve4.g(e52, true);
                                                            lw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    lw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                g2.L = charSequenceArr32;
                                g2.K = onClickListener32;
                                g2.show();
                                lw0Var2.G = g2;
                            }
                            g2.Q = true;
                            g2.O = str4;
                            g2.P = false;
                            CharSequence[] charSequenceArr322 = {qf6.M0(2131747508, null), qf6.M0(2131754934, null), qf6.M0(2131751719, null)};
                            DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: wv0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    xv0 xv0Var2 = xv0Var;
                                    switch (b6) {
                                        case 0:
                                            lw0 lw0Var22 = xv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pl.g(str6);
                                                        pw0 pw0Var = lw0Var22.R;
                                                        if (pw0Var != null) {
                                                            new c41(pw0Var, pw0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(qf6.M0(2131742469, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) lw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        pw0 pw0Var2 = lw0Var22.R;
                                                        if (pw0Var2 != null) {
                                                            new c41(pw0Var2, pw0Var2.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        ve4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", lw0Var22.getContext().getPackageName());
                                                    lw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    ve4.g(e42, true);
                                                    lw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            lw0 lw0Var3 = xv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pl.g(str6);
                                                        pw0 pw0Var3 = lw0Var3.R;
                                                        if (pw0Var3 != null) {
                                                            new c41(pw0Var3, pw0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", lw0Var3.getContext().getPackageName());
                                                        lw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        ve4.g(e52, true);
                                                        lw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                lw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            g2.L = charSequenceArr322;
                            g2.K = onClickListener322;
                            g2.show();
                            lw0Var2.G = g2;
                    }
                }
            });
            return true;
        }
        if (hitTestResult.getType() != 5) {
            return false;
        }
        final String extra2 = hitTestResult.getExtra();
        pl.e3(new Runnable(this) { // from class: vv0
            public final /* synthetic */ xv0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(8:22|23|24|(4:28|30|31|32)|37|30|31|32) */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
            
                r4 = e;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                String str;
                String str2;
                Uri parse;
                String str3;
                String str4;
                byte b3 = b2;
                final String str5 = extra2;
                final xv0 xv0Var = this.b;
                final byte b4 = 0;
                final byte b5 = 1;
                switch (b3) {
                    case 0:
                        lw0 lw0Var = xv0Var.a;
                        ly0 g = ep9.g(1, null, lw0Var.getContext(), false);
                        try {
                            parse = Uri.parse(str5);
                        } catch (Exception e) {
                            try {
                                ve4.g(e, false);
                            } catch (Exception e2) {
                                e = e2;
                                str = str5;
                                ve4.g(e, true);
                                str2 = str;
                                g.Q = true;
                                g.O = str2;
                                g.P = false;
                                CharSequence[] charSequenceArr22 = {qf6.M0(2131747506, null), qf6.M0(2131747508, null), qf6.M0(2131751724, null)};
                                DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: wv0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        xv0 xv0Var2 = xv0Var;
                                        switch (b6) {
                                            case 0:
                                                lw0 lw0Var22 = xv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pl.g(str6);
                                                            pw0 pw0Var = lw0Var22.R;
                                                            if (pw0Var != null) {
                                                                new c41(pw0Var, pw0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(qf6.M0(2131742469, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) lw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            pw0 pw0Var2 = lw0Var22.R;
                                                            if (pw0Var2 != null) {
                                                                new c41(pw0Var2, pw0Var2.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            ve4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", lw0Var22.getContext().getPackageName());
                                                        lw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        ve4.g(e42, true);
                                                        lw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                lw0 lw0Var3 = xv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pl.g(str6);
                                                            pw0 pw0Var3 = lw0Var3.R;
                                                            if (pw0Var3 != null) {
                                                                new c41(pw0Var3, pw0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", lw0Var3.getContext().getPackageName());
                                                            lw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            ve4.g(e52, true);
                                                            lw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    lw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                g.L = charSequenceArr22;
                                g.K = onClickListener22;
                                g.show();
                                lw0Var.G = g;
                                return;
                            }
                        }
                        if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                            str = l11.x(parse, null, null, l11.a(parse.getHost()), null);
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            g.Q = true;
                            g.O = str2;
                            g.P = false;
                            CharSequence[] charSequenceArr222 = {qf6.M0(2131747506, null), qf6.M0(2131747508, null), qf6.M0(2131751724, null)};
                            DialogInterface.OnClickListener onClickListener222 = new DialogInterface.OnClickListener() { // from class: wv0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    xv0 xv0Var2 = xv0Var;
                                    switch (b6) {
                                        case 0:
                                            lw0 lw0Var22 = xv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pl.g(str6);
                                                        pw0 pw0Var = lw0Var22.R;
                                                        if (pw0Var != null) {
                                                            new c41(pw0Var, pw0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(qf6.M0(2131742469, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) lw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        pw0 pw0Var2 = lw0Var22.R;
                                                        if (pw0Var2 != null) {
                                                            new c41(pw0Var2, pw0Var2.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        ve4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", lw0Var22.getContext().getPackageName());
                                                    lw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    ve4.g(e42, true);
                                                    lw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            lw0 lw0Var3 = xv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pl.g(str6);
                                                        pw0 pw0Var3 = lw0Var3.R;
                                                        if (pw0Var3 != null) {
                                                            new c41(pw0Var3, pw0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", lw0Var3.getContext().getPackageName());
                                                        lw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        ve4.g(e52, true);
                                                        lw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                lw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            g.L = charSequenceArr222;
                            g.K = onClickListener222;
                            g.show();
                            lw0Var.G = g;
                        }
                        str = str5;
                        str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                        g.Q = true;
                        g.O = str2;
                        g.P = false;
                        CharSequence[] charSequenceArr2222 = {qf6.M0(2131747506, null), qf6.M0(2131747508, null), qf6.M0(2131751724, null)};
                        DialogInterface.OnClickListener onClickListener2222 = new DialogInterface.OnClickListener() { // from class: wv0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b5;
                                String str6 = str5;
                                xv0 xv0Var2 = xv0Var;
                                switch (b6) {
                                    case 0:
                                        lw0 lw0Var22 = xv0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    pl.g(str6);
                                                    pw0 pw0Var = lw0Var22.R;
                                                    if (pw0Var != null) {
                                                        new c41(pw0Var, pw0Var.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                    if (guessFileName == null) {
                                                        guessFileName = "image.png";
                                                    }
                                                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                    request.setMimeType("image/*");
                                                    request.setDescription(qf6.M0(2131742469, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) lw0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    pw0 pw0Var2 = lw0Var22.R;
                                                    if (pw0Var2 != null) {
                                                        new c41(pw0Var2, pw0Var2.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    ve4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", lw0Var22.getContext().getPackageName());
                                                lw0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                ve4.g(e42, true);
                                                lw0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        lw0 lw0Var3 = xv0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    pl.g(str6);
                                                    pw0 pw0Var3 = lw0Var3.R;
                                                    if (pw0Var3 != null) {
                                                        new c41(pw0Var3, pw0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", lw0Var3.getContext().getPackageName());
                                                    lw0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    ve4.g(e52, true);
                                                    lw0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            lw0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        g.L = charSequenceArr2222;
                        g.K = onClickListener2222;
                        g.show();
                        lw0Var.G = g;
                        break;
                    default:
                        lw0 lw0Var2 = xv0Var.a;
                        ly0 g2 = ep9.g(1, null, lw0Var2.getContext(), false);
                        try {
                            Uri parse2 = Uri.parse(str5);
                            str3 = l11.x(parse2, null, null, l11.a(parse2.getHost()), null);
                        } catch (Exception e3) {
                            try {
                                ve4.g(e3, false);
                                str3 = str5;
                            } catch (Exception e4) {
                                e = e4;
                                str3 = str5;
                                ve4.g(e, true);
                                str4 = str3;
                                g2.Q = true;
                                g2.O = str4;
                                g2.P = false;
                                CharSequence[] charSequenceArr322 = {qf6.M0(2131747508, null), qf6.M0(2131754934, null), qf6.M0(2131751719, null)};
                                DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: wv0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        xv0 xv0Var2 = xv0Var;
                                        switch (b6) {
                                            case 0:
                                                lw0 lw0Var22 = xv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pl.g(str6);
                                                            pw0 pw0Var = lw0Var22.R;
                                                            if (pw0Var != null) {
                                                                new c41(pw0Var, pw0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(qf6.M0(2131742469, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) lw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            pw0 pw0Var2 = lw0Var22.R;
                                                            if (pw0Var2 != null) {
                                                                new c41(pw0Var2, pw0Var2.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            ve4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", lw0Var22.getContext().getPackageName());
                                                        lw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        ve4.g(e42, true);
                                                        lw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                lw0 lw0Var3 = xv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            pl.g(str6);
                                                            pw0 pw0Var3 = lw0Var3.R;
                                                            if (pw0Var3 != null) {
                                                                new c41(pw0Var3, pw0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", lw0Var3.getContext().getPackageName());
                                                            lw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            ve4.g(e52, true);
                                                            lw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    lw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                g2.L = charSequenceArr322;
                                g2.K = onClickListener322;
                                g2.show();
                                lw0Var2.G = g2;
                            }
                        }
                        try {
                            str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                        } catch (Exception e5) {
                            e = e5;
                            ve4.g(e, true);
                            str4 = str3;
                            g2.Q = true;
                            g2.O = str4;
                            g2.P = false;
                            CharSequence[] charSequenceArr3222 = {qf6.M0(2131747508, null), qf6.M0(2131754934, null), qf6.M0(2131751719, null)};
                            DialogInterface.OnClickListener onClickListener3222 = new DialogInterface.OnClickListener() { // from class: wv0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    xv0 xv0Var2 = xv0Var;
                                    switch (b6) {
                                        case 0:
                                            lw0 lw0Var22 = xv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pl.g(str6);
                                                        pw0 pw0Var = lw0Var22.R;
                                                        if (pw0Var != null) {
                                                            new c41(pw0Var, pw0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(qf6.M0(2131742469, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) lw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        pw0 pw0Var2 = lw0Var22.R;
                                                        if (pw0Var2 != null) {
                                                            new c41(pw0Var2, pw0Var2.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        ve4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", lw0Var22.getContext().getPackageName());
                                                    lw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    ve4.g(e42, true);
                                                    lw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            lw0 lw0Var3 = xv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        pl.g(str6);
                                                        pw0 pw0Var3 = lw0Var3.R;
                                                        if (pw0Var3 != null) {
                                                            new c41(pw0Var3, pw0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", lw0Var3.getContext().getPackageName());
                                                        lw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        ve4.g(e52, true);
                                                        lw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                lw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            g2.L = charSequenceArr3222;
                            g2.K = onClickListener3222;
                            g2.show();
                            lw0Var2.G = g2;
                        }
                        g2.Q = true;
                        g2.O = str4;
                        g2.P = false;
                        CharSequence[] charSequenceArr32222 = {qf6.M0(2131747508, null), qf6.M0(2131754934, null), qf6.M0(2131751719, null)};
                        DialogInterface.OnClickListener onClickListener32222 = new DialogInterface.OnClickListener() { // from class: wv0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b4;
                                String str6 = str5;
                                xv0 xv0Var2 = xv0Var;
                                switch (b6) {
                                    case 0:
                                        lw0 lw0Var22 = xv0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    pl.g(str6);
                                                    pw0 pw0Var = lw0Var22.R;
                                                    if (pw0Var != null) {
                                                        new c41(pw0Var, pw0Var.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                    if (guessFileName == null) {
                                                        guessFileName = "image.png";
                                                    }
                                                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                    request.setMimeType("image/*");
                                                    request.setDescription(qf6.M0(2131742469, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) lw0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    pw0 pw0Var2 = lw0Var22.R;
                                                    if (pw0Var2 != null) {
                                                        new c41(pw0Var2, pw0Var2.e).Q(R.raw.ic_download, 36, pl.U2(qf6.a0(null, null, 2131742468, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    ve4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", lw0Var22.getContext().getPackageName());
                                                lw0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                ve4.g(e42, true);
                                                lw0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        lw0 lw0Var3 = xv0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    pl.g(str6);
                                                    pw0 pw0Var3 = lw0Var3.R;
                                                    if (pw0Var3 != null) {
                                                        new c41(pw0Var3, pw0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", lw0Var3.getContext().getPackageName());
                                                    lw0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    ve4.g(e52, true);
                                                    lw0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            lw0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        g2.L = charSequenceArr32222;
                        g2.K = onClickListener32222;
                        g2.show();
                        lw0Var2.G = g2;
                }
            }
        });
        return true;
    }
}
